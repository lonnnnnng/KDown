package dev.kdown.android.ui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** 作者: long；菜单必须贴近触发项，同时保证屏幕边缘和窄屏下仍可见可点击。 */
class MenuPositionTest {
    @Test fun opensBelowWhenSpaceIsAvailable() {
        assertEquals(Offset(100f, 128f), menuPosition(Rect(100f, 80f, 300f, 120f), Size(360f, 640f), Size(200f, 180f), 8f))
    }
    @Test fun flipsAboveNearBottom() {
        assertEquals(Offset(100f, 392f), menuPosition(Rect(100f, 580f, 300f, 620f), Size(360f, 640f), Size(200f, 180f), 8f))
    }
    @Test fun constrainsPartlyOffscreenSource() {
        val offset = menuPosition(Rect(-50f, 400f, 350f, 650f), Size(320f, 480f), Size(300f, 450f), 8f)
        assertTrue(offset.x >= 0 && offset.x + 300 <= 320)
        assertTrue(offset.y >= 0 && offset.y + 450 <= 480)
    }
    @Test fun missingSourceUsesCenteredFallback() {
        assertEquals(Offset(30f, 140f), menuPosition(null, Size(360f, 640f), Size(300f, 360f), 8f))
    }
}
