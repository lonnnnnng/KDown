package dev.kdown.android.ui.queue

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.i18n.*
import dev.kdown.android.viewmodel.NativeViewModel

@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
internal fun TaskRow(task: QueueTask, model: NativeViewModel, onTaskOrigin: (Rect) -> Unit = {}) {
    var origin by remember { mutableStateOf(Rect.Zero) }
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val pressScale by animateFloatAsState(if (pressed) 0.985f else 1f, label = "task-press")
    val tint = when (task.state) {
        "finished", "handed-off" -> FluxPalette.success
        "failed" -> FluxPalette.danger
        "paused" -> FluxPalette.warning
        else -> FluxPalette.accentStrong
    }
    val background = when (task.state) {
        "finished", "handed-off" -> FluxPalette.surfaceCard
        "failed" -> FluxPalette.dangerSurfaceSoft
        "paused" -> FluxPalette.warningSurfaceSoft
        else -> FluxPalette.surfaceCard
    }
    val fill = if (task.state == "running") FluxPalette.progressTrack else background
    val divider = FluxPalette.border
    val progress by animateFloatAsState(task.progress, label = "task-progress")
    Column(
        Modifier.fillMaxWidth().heightIn(min = 104.dp).onGloballyPositioned { origin = it.boundsInWindow() }
            .graphicsLayer { scaleX = pressScale; scaleY = pressScale }.background(background).drawBehind {
            // 作者: long；只有运行态使用蓝色进度填充，终态用轻量状态底色，避免完成任务比活动任务更抢眼。
            if ((task.totalBytes ?: 0L) > 0) drawRect(fill, size = Size(size.width * progress, size.height))
            drawLine(divider.copy(alpha = 0.65f), Offset(0f, size.height), Offset(size.width, size.height), 1f)
        }.combinedClickable(
            interactionSource = interaction, indication = null,
            onClick = {
                onTaskOrigin(origin)
                when {
                    task.isTorrentResource -> model.showTorrentDetails(task)
                    task.state == "paused" -> model.resume(task)
                    task.state == "running" && !task.deliveryPending -> model.pause(task)
                }
            },
            onLongClick = { onTaskOrigin(origin); model.showTaskActions(task) },
        ).padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(verticalAlignment = Alignment.Top) {
            FileSymbol(task.displayName, task.isTorrentResource)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.Top) {
                    Text(task.displayName, Modifier.weight(1f), fontSize = 16.sp, lineHeight = 21.sp, color = FluxPalette.textPrimary)
                    Spacer(Modifier.width(10.dp))
                    Text(
                        when {
                            task.deliveryPending -> tr(Str.DeliveryProcessing)
                            task.state == "running" && (task.totalBytes ?: 0) > 0 -> "${(task.progress * 100).toInt()}%"
                            task.state == "finished" -> tr(Str.DoneShort)
                            else -> task.stateLabel(LocalLanguage.current)
                        },
                        modifier = Modifier.background(tint.copy(alpha = 0.08f), CircleShape).padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 12.sp, lineHeight = 16.sp, color = tint,
                    )
                }
                FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("${formatBytes(task.downloadedBytes)} / ${task.totalBytes?.let(::formatBytes) ?: tr(Str.Unknown)}",
                        fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.textSecondary)
                    if (task.state == "running" && !task.deliveryPending) {
                        Text("${formatBytes(task.speedBytesPerSecond)}/s", fontSize = 17.sp, lineHeight = 22.sp, color = FluxPalette.accentStrong)
                    } else if (task.state == "finished") {
                        Text(task.finishedAtMs?.let(::formatTaskTime) ?: "--", fontSize = 12.sp, lineHeight = 18.sp, color = FluxPalette.textSecondary)
                    }
                }
                if (task.startedAtMs != null) {
                    FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Schedule, tr(Str.FieldStartedAt), Modifier.size(12.dp), tint = FluxPalette.textMuted)
                            Spacer(Modifier.width(4.dp))
                            Text(formatTaskTime(task.startedAtMs), fontSize = 11.sp, lineHeight = 16.sp, color = FluxPalette.textMuted)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Timer, tr(Str.FieldElapsed), Modifier.size(12.dp), tint = FluxPalette.textMuted)
                            Spacer(Modifier.width(4.dp))
                            Text(formatDuration(task.startedAtMs, task.finishedAtMs ?: System.currentTimeMillis(), LocalLanguage.current),
                                fontSize = 11.sp, lineHeight = 16.sp, color = FluxPalette.textMuted)
                        }
                        task.hlsSegmentLabel(LocalLanguage.current)?.takeIf { task.state == "running" }?.let {
                            Text(it, fontSize = 10.sp, lineHeight = 16.sp, color = FluxPalette.textMuted)
                        }
                    }
                }
                if (task.state == "failed") localizedError(task.errorCode, task.error)?.let {
                    Text(it, fontSize = 11.sp, lineHeight = 17.sp, color = FluxPalette.danger, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }
    }
}
