package dev.kdown.android.ui

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.unit.Density
import androidx.test.ext.junit.runners.AndroidJUnit4
import dev.kdown.android.ui.newtask.NewTaskDialog
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** 作者: long；窄屏与大字体仍需保留关闭、扫码、粘贴和确认入口，避免弹框扩大后把操作挤出可见区。 */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], qualifiers = "w360dp-h640dp-xhdpi")
class NewTaskLayoutTest {
    @get:Rule val compose = createComposeRule()

    private fun render(fontScale: Float, onDismiss: () -> Unit = {}) {
        compose.setContent {
            val density = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(density.density, fontScale)) {
                KDownKotlinTheme {
                    NewTaskDialog(
                        defaultOutputPath = "Downloads", credentialReferences = emptyList(),
                        hlsVariants = emptyList(), hlsAudioRenditions = emptyList(),
                        hlsVariantsSource = null, hlsVariantsLoading = false, hlsVariantsError = null,
                        onLoadHlsVariants = {}, torrentMetadataLoading = false, torrentMetadataError = null,
                        newTaskSubmitting = false, newTaskError = null, onSourceChanged = {},
                        onDismiss = onDismiss, onConfirm = { _, _, _, _, _, _, _, _ -> },
                    )
                }
            }
        }
    }

    @Test fun narrowDialogKeepsIndependentHeaderActions() {
        var dismissed = false
        render(1f) { dismissed = true }
        compose.onNodeWithContentDescription("读取剪切板").assertIsDisplayed()
        compose.onNodeWithContentDescription("扫描二维码").assertIsDisplayed()
        // 作者: long；JVM 检查按钮语义与回调，窗口触控分发另由真机验证，不能用 Robolectric 注入代替。
        compose.onNodeWithContentDescription("关闭").assertIsDisplayed().performSemanticsAction(SemanticsActions.OnClick)
        compose.runOnIdle { assertTrue(dismissed) }
    }

    @Test fun largeFontKeepsTitleAndFooterVisible() {
        render(1.3f)
        compose.onNodeWithText("新建下载").assertIsDisplayed()
        compose.onNodeWithText("开始下载").assertIsDisplayed()
        compose.onNodeWithContentDescription("读取剪切板").assertIsDisplayed()
        compose.onNodeWithContentDescription("扫描二维码").assertIsDisplayed()
    }
}
