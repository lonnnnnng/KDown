package dev.kdown.android.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.SideEffect
import org.junit.Assert.assertEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** 作者: long；多层菜单退场期间保留内容，快速重新打开时不能被上一轮动画清掉。 */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class ModalLifecycleTest {
    @get:Rule val compose = createComposeRule()

    @Test fun animationDoesNotRecomposeStaticContentEveryFrame() {
        var compositions = 0
        compose.mainClock.autoAdvance = false
        compose.setContent { FluxModalHost("菜单") {
            SideEffect { compositions++ }
            Text(it)
        } }
        compose.mainClock.advanceTimeBy(32)
        val initial = compositions
        compose.mainClock.advanceTimeBy(500)
        compose.runOnIdle { assertEquals(initial, compositions) }
    }

    @Test fun closingKeepsContentUntilExitFinishes() {
        val value = mutableStateOf<String?>("资源清单")
        compose.mainClock.autoAdvance = false
        compose.setContent { FluxModalHost(value.value) { Text(it) } }
        compose.mainClock.advanceTimeBy(1_000)
        compose.runOnIdle { value.value = null }
        compose.mainClock.advanceTimeByFrame()
        compose.onNodeWithText("资源清单").assertExists()
        compose.mainClock.advanceTimeBy(400)
        compose.onNodeWithText("资源清单").assertDoesNotExist()
    }

    @Test fun reopeningDuringExitKeepsNewContent() {
        val value = mutableStateOf<String?>("旧菜单")
        compose.mainClock.autoAdvance = false
        compose.setContent { FluxModalHost(value.value) { Text(it) } }
        compose.mainClock.advanceTimeBy(1_000)
        compose.runOnIdle { value.value = null }
        compose.mainClock.advanceTimeBy(64)
        compose.runOnIdle { value.value = "新菜单" }
        compose.mainClock.advanceTimeBy(1_000)
        compose.onNodeWithText("新菜单").assertExists()
        compose.onNodeWithText("旧菜单").assertDoesNotExist()
    }
}
