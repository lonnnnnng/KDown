package dev.kdown.android.ui

import android.animation.ValueAnimator
import android.os.Build
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.*
import kotlin.math.*

/** 作者: long；超椭圆在直边处逐渐增加曲率，让大容器与小区块共享连续圆角。 */
internal data class ContinuousShape(val radius: Dp, val roundTop: Boolean = true, val roundBottom: Boolean = true) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val r = with(density) { radius.toPx() }.coerceAtMost(min(size.width, size.height) / 2f)
        val top = if (roundTop) r else 0f
        val bottom = if (roundBottom) r else 0f
        val path = Path()
        fun corner(cx: Float, cy: Float, radius: Float, start: Double) {
            for (i in 0..24) {
                val a = start + i * PI / 48
                val x = cos(a); val y = sin(a)
                path.lineTo(cx + radius * (sign(x) * sqrt(abs(x))).toFloat(), cy + radius * (sign(y) * sqrt(abs(y))).toFloat())
            }
        }
        path.moveTo(top, 0f)
        path.lineTo(size.width - top, 0f); corner(size.width - top, top, top, -PI / 2)
        path.lineTo(size.width, size.height - bottom); corner(size.width - bottom, size.height - bottom, bottom, 0.0)
        path.lineTo(bottom, size.height); corner(bottom, size.height - bottom, bottom, PI / 2)
        path.lineTo(0f, top); corner(top, top, top, PI)
        path.close()
        return Outline.Generic(path)
    }
}

internal data class ModalMotion(val progress: State<Float> = mutableStateOf(1f), val origin: Rect? = null, val covered: Boolean = false, val closing: Boolean = false)
internal val LocalModalMotion = staticCompositionLocalOf { ModalMotion() }

// 作者: long；最低支持 Android 7，系统动画开关查询只在 Android 8 以上提供。
private fun motionEnabled() = Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled()

/** 作者: long；保留退场中的最后一份内容，动画结束再卸载，避免清空状态导致菜单瞬间消失。 */
@Composable
internal fun <T : Any> FluxModalHost(value: T?, origin: Rect? = null, covered: Boolean = false, content: @Composable (T) -> Unit) {
    var retained by remember { mutableStateOf(value) }
    val progress = remember { Animatable(0f) }
    val latest by rememberUpdatedState(value)
    SideEffect { if (value != null) retained = value }
    LaunchedEffect(value != null) {
        if (value != null) progress.animateTo(1f, spring(dampingRatio = 0.85f, stiffness = 311f))
        else {
            progress.animateTo(0f, tween(if (origin == null) 240 else 340, easing = FastOutSlowInEasing))
            if (latest == null) retained = null
        }
    }
    (value ?: retained)?.let {
        // 作者: long；Local 只传稳定 State，进度在绘制阶段读取，不让整份表单随每帧重组。
        val motion = remember(progress, origin, covered, value == null) { ModalMotion(progress.asState(), origin, covered, value == null) }
        CompositionLocalProvider(LocalModalMotion provides motion) { content(it) }
    }
}

/** 作者: long；交互反馈统一缩放、不增加大块点击底色；系统关闭动画时立即响应。 */
internal fun Modifier.fluxPress(onClick: () -> Unit, enabled: Boolean = true, role: Role? = Role.Button): Modifier = composed {
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed && enabled) 0.96f else 1f,
        animationSpec = if (motionEnabled()) spring(0.8f, 650f) else snap(), label = "press")
    graphicsLayer { scaleX = scale; scaleY = scale }.clickable(source, indication = null, enabled = enabled, role = role, onClick = onClick)
}

@Composable
internal fun FluxSkeleton(modifier: Modifier = Modifier) {
    val alpha = if (motionEnabled()) {
        val transition = rememberInfiniteTransition(label = "skeleton")
        transition.animateFloat(0.42f, 0.82f, infiniteRepeatable(tween(900), RepeatMode.Reverse), label = "skeleton-opacity")
    } else remember { mutableStateOf(0.6f) }
    Box(modifier.graphicsLayer { this.alpha = alpha.value }.background(FluxPalette.surfaceMuted, CircleShape))
}

@Composable
internal fun FluxGroup(content: @Composable ColumnScope.() -> Unit) {
    Surface(Modifier.fillMaxWidth(), shape = ContinuousShape(24.dp), color = FluxPalette.surfaceCard, tonalElevation = 0.dp) {
        Column(content = content)
    }
}

/** 作者: long；优先贴近触发行下方，空间不足时翻到上方，仍不足则约束在可见安全区。 */
internal fun menuPosition(source: Rect?, viewport: Size, menu: Size, gap: Float): Offset {
    val maxX = (viewport.width - menu.width).coerceAtLeast(0f)
    val maxY = (viewport.height - menu.height).coerceAtLeast(0f)
    if (source == null) return Offset(maxX / 2f, maxY / 2f)
    val y = when {
        source.bottom + gap + menu.height <= viewport.height -> source.bottom + gap
        source.top - gap - menu.height >= 0f -> source.top - gap - menu.height
        else -> source.center.y - menu.height / 2f
    }
    return Offset((source.right - menu.width).coerceIn(0f, maxX), y.coerceIn(0f, maxY))
}
