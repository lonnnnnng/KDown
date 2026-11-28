package dev.kdown.android.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.InsertDriveFile
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import dev.kdown.android.ui.i18n.*

/** 作者: long；所有任务弹框共用固定标题和操作区，长清单或键盘出现时只滚动正文。 */
@Composable
internal fun FluxDialog(
    title: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    expanded: Boolean = false,
    anchored: Boolean = false,
    dismissEnabled: Boolean = true,
    actionSlots: Int = 0,
    actions: @Composable RowScope.() -> Unit = {},
    footer: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val motion = LocalModalMotion.current
    var rootBounds by remember { mutableStateOf(Rect.Zero) }
    var panelSize by remember { mutableStateOf(Size.Zero) }
    var drag by remember { mutableFloatStateOf(0f) }
    val dragOffset by animateFloatAsState(drag, spring(0.9f, 750f), label = "sheet-drag")
    val coveredScale by animateFloatAsState(if (motion.covered) 0.97f else 1f, spring(0.9f, 400f), label = "sheet-layer")
    Dialog(
        onDismissRequest = { if (dismissEnabled) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false,
            dismissOnBackPress = dismissEnabled, dismissOnClickOutside = dismissEnabled),
    ) {
        val view = LocalView.current
        val lightSystemBars = MaterialTheme.colorScheme.background.luminance() > 0.5f
        DisposableEffect(view, lightSystemBars) {
            (view.parent as? DialogWindowProvider)?.window?.let { window ->
                // 作者: long；Android 16 会给旧 Compose Dialog 再扣一次状态栏，显式取消窗口裁切后由 Compose 统一消费安全区。
                androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false)
                // 作者: long；Dialog 使用独立窗口，状态栏图标也必须跟随当前应用主题，不能回退到平台浅色默认值。
                androidx.core.view.WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = lightSystemBars
                    isAppearanceLightNavigationBars = lightSystemBars
                }
                if (android.os.Build.VERSION.SDK_INT >= 30) {
                    window.attributes = window.attributes.apply {
                        setFitInsetsTypes(0)
                        layoutInDisplayCutoutMode = android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS
                    }
                }
            }
            onDispose { }
        }
        LaunchedEffect(view, motion.progress) {
            snapshotFlow { motion.progress.value }.collect { progress ->
                (view.parent as? DialogWindowProvider)?.window?.setDimAmount(0.24f * progress.coerceIn(0f, 1f))
            }
        }
        // 作者: long；按键盘剩余的真实可用高度测量弹框，正文缩短而底部确认按钮始终留在 IME 上方。
        BoxWithConstraints(Modifier.fillMaxSize().pointerInput(dismissEnabled, onDismiss) {
            detectTapGestures { if (dismissEnabled) onDismiss() }
        }.systemBarsPadding().imePadding().padding(horizontal = 12.dp, vertical = 12.dp)
            .onGloballyPositioned { rootBounds = it.boundsInWindow() }) {
        val density = LocalDensity.current
        val viewport = Size(constraints.maxWidth.toFloat(), constraints.maxHeight.toFloat())
        val source = motion.origin?.translate(-rootBounds.topLeft)
        val target = menuPosition(source, viewport, panelSize, with(density) { 8.dp.toPx() })
        val placement = if (anchored) Modifier.align(Alignment.TopStart).offset { IntOffset(target.x.roundToInt(), target.y.roundToInt()) }
            else Modifier.align(Alignment.BottomCenter)
        Surface(
            modifier = modifier.then(placement).pointerInput(Unit) { detectTapGestures {} }
                .widthIn(max = if (anchored) 304.dp else 520.dp).fillMaxWidth()
                .then(if (expanded) Modifier.height(maxHeight * 0.94f)
                    else Modifier.heightIn(max = maxHeight * (if (anchored) 0.84f else 0.96f)))
                .onSizeChanged { panelSize = Size(it.width.toFloat(), it.height.toFloat()) }
                .graphicsLayer {
                    val p = motion.progress.value
                    alpha = p.coerceIn(0f, 1f)
                    val startScale = if (anchored && motion.origin != null) 0.3f else 0.93f
                    scaleX = (startScale + (1f - startScale) * p) * coveredScale
                    scaleY = scaleX
                    val origin = source?.center
                    // 作者: long；菜单按真实触发位置展开并收回，底部表单沿竖轴进入，避免跳到无关联位置。
                    translationX = if (anchored && origin != null) (origin.x - target.x - size.width / 2) * (1f - p) else 0f
                    translationY = (if (anchored && origin != null) (origin.y - target.y - size.height / 2) * (1f - p) else 84.dp.toPx() * (1f - p)) + dragOffset
                },
            shape = ContinuousShape(if (anchored) 24.dp else 28.dp),
            color = if (anchored) FluxPalette.floating else FluxPalette.surfaceCard, tonalElevation = 0.dp,
        ) {
            Column {
                if (!anchored) Box(Modifier.fillMaxWidth().height(20.dp).pointerInput(dismissEnabled) {
                    // 作者: long；只在把手区接收下拉，文件清单仍保留自身滚动，未达到阈值时弹回原位。
                    detectVerticalDragGestures(onDragCancel = { drag = 0f }, onDragEnd = {
                        if (dismissEnabled && drag > 64.dp.toPx()) onDismiss()
                        drag = 0f
                    }) { change, amount ->
                        if (dismissEnabled) { change.consume(); drag = (drag + amount).coerceAtLeast(0f) }
                    }
                }, contentAlignment = Alignment.Center) {
                    Box(Modifier.size(32.dp, 4.dp).background(FluxPalette.border, CircleShape))
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp).heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                    val sideWidth = (actionSlots.coerceAtLeast(1) * 48).dp
                    Box(Modifier.width(sideWidth)) {
                        IconButton(onClick = onDismiss, enabled = dismissEnabled) {
                            Box(Modifier.size(30.dp).background(FluxPalette.surfaceMuted, CircleShape), contentAlignment = Alignment.Center) {
                                Icon(Icons.Outlined.Close, tr(Str.Close), Modifier.size(18.dp), tint = FluxPalette.textSecondary)
                            }
                        }
                    }
                    Text(title, Modifier.weight(1f), fontSize = 17.sp, lineHeight = 22.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center, color = FluxPalette.textPrimary)
                    Row(Modifier.width(sideWidth), horizontalArrangement = Arrangement.End, content = actions)
                }
                Column(Modifier.weight(1f, fill = expanded), content = content)
                if (footer != null) {
                    Box(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp)) { footer() }
                }
            }
        }
        if (motion.closing) Box(Modifier.matchParentSize().pointerInput(Unit) { detectTapGestures {} })
        }
    }
}

@Composable
internal fun FluxField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    lines: Int = 1,
    enabled: Boolean = true,
    placeholder: String = "",
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    var focused by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.textSecondary)
        BasicTextField(
            value = value, onValueChange = onValueChange, enabled = enabled,
            minLines = lines, maxLines = lines, singleLine = lines == 1,
            visualTransformation = visualTransformation,
            textStyle = TextStyle(fontSize = 16.sp, lineHeight = 21.sp, color = FluxPalette.textPrimary),
            cursorBrush = SolidColor(FluxPalette.accent),
            modifier = Modifier.fillMaxWidth().semantics { contentDescription = label }.onFocusChanged { focused = it.isFocused }
                .background(FluxPalette.surfaceMutedAlt, ContinuousShape(16.dp))
                .then(if (focused) Modifier.border(1.dp, FluxPalette.accent.copy(alpha = 0.55f), ContinuousShape(16.dp)) else Modifier)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            decorationBox = { input ->
                Box {
                    if (value.isEmpty()) Text(placeholder, fontSize = 15.sp, lineHeight = 21.sp, color = FluxPalette.textMuted)
                    input()
                }
            },
        )
    }
}

@Composable
internal fun FileSymbol(name: String, folder: Boolean = false, modifier: Modifier = Modifier) {
    val extension = name.substringAfterLast('.', "").lowercase()
    val symbol = when {
        folder -> Icons.Outlined.Folder
        extension in setOf("mp4", "mkv", "ts", "webm", "mov", "m3u8") -> Icons.Outlined.Movie
        extension in setOf("mp3", "aac", "flac", "m4a", "wav") -> Icons.Outlined.AudioFile
        extension in setOf("zip", "7z", "rar", "gz", "apk", "exe", "dmg") -> Icons.Outlined.Inventory2
        extension in setOf("jpg", "png", "jpeg", "webp") -> Icons.Outlined.Image
        else -> Icons.AutoMirrored.Outlined.InsertDriveFile
    }
    Box(modifier.size(38.dp).background(FluxPalette.surfaceTint, ContinuousShape(15.dp)), contentAlignment = Alignment.Center) {
        Icon(symbol, null, Modifier.size(21.dp), tint = FluxPalette.accentStrong)
    }
}

@Composable
internal fun FluxError(title: String, detail: String) {
    var expanded by remember(detail) { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth().background(FluxPalette.dangerSurface, ContinuousShape(20.dp)).padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.ErrorOutline, null, Modifier.size(18.dp), tint = FluxPalette.danger)
            Spacer(Modifier.width(8.dp))
            Text(title, Modifier.weight(1f), fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.danger)
            IconButton(onClick = { expanded = !expanded }, modifier = Modifier.size(32.dp)) {
                Icon(if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                    tr(Str.TaskProperties), Modifier.size(18.dp), tint = FluxPalette.danger)
            }
        }
        SelectionContainer { Text(detail, fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.dangerText,
            maxLines = if (expanded) Int.MAX_VALUE else 2, overflow = TextOverflow.Ellipsis) }
    }
}
