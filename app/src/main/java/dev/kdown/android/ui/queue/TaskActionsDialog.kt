package dev.kdown.android.ui.queue
import dev.kdown.android.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.queue.*
import dev.kdown.android.ui.settings.*
import dev.kdown.android.ui.newtask.*

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.viewmodel.*
import dev.kdown.android.ui.i18n.*

@Composable
internal fun TaskActionsDialog(
    task: QueueTask,
    onDismiss: () -> Unit,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onRetry: () -> Unit,
    onOpen: () -> Unit,
    onShare: () -> Unit,
    onCopySource: () -> Unit,
    onDetails: () -> Unit,
    onProperties: () -> Unit,
    onRemove: () -> Unit,
) {
    FluxDialog(tr(Str.TaskActions), onDismiss, anchored = true) {
            Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
                Row(Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    FileSymbol(task.displayName, task.isTorrentResource)
                    Spacer(Modifier.width(12.dp))
                    Text(task.displayName, fontSize = 15.sp, lineHeight = 20.sp, color = FluxPalette.textPrimary)
                }
                val failure = localizedError(task.errorCode, task.error)
                if (task.state == "failed" && failure != null) {
                    Column(Modifier.padding(horizontal = 20.dp)) { FluxError(tr(Str.FieldFailureReason), failure) }
                }
                Spacer(Modifier.height(4.dp))
                if (task.state == "running" && !task.deliveryPending) {
                    TaskActionButton(Icons.Outlined.Pause, tr(Str.Pause), onPause)
                } else if (task.state == "paused") {
                    TaskActionButton(Icons.Outlined.PlayArrow, tr(Str.Continue), onResume)
                }
                if (task.state == "failed") {
                    TaskActionButton(Icons.Outlined.Refresh, tr(Str.Retry), onRetry)
                } else if (task.state == "finished") {
                    // 作者: long
                    // 完成任务重新运行需要清理旧断点并重新请求源文件；单独使用“重新下载”文案，避免和失败任务的“重试”混淆。
                    TaskActionButton(Icons.Outlined.Refresh, tr(Str.Redownload), onRetry)
                }
                val selectedTorrentFiles = task.torrentFiles.count {
                    task.torrentFileIndices.isEmpty() || it.index in task.torrentFileIndices
                }
                if (task.state == "finished" && selectedTorrentFiles <= 1) {
                    TaskActionButton(Icons.AutoMirrored.Outlined.OpenInNew, tr(Str.OpenFile), onOpen)
                    TaskActionButton(Icons.Outlined.Share, tr(Str.ShareFile), onShare)
                }
                if (task.isTorrentResource) {
                    TaskActionButton(Icons.Outlined.FolderOpen, tr(Str.ResourceDetails), onDetails)
                }
                TaskActionButton(Icons.Outlined.Info, tr(Str.Properties), onProperties)
                TaskActionButton(Icons.Outlined.ContentCopy, tr(Str.CopyLink), onCopySource)
                TaskActionButton(Icons.Outlined.DeleteOutline, tr(Str.DeleteTask), onRemove, destructive = true)
            }
    }
}

@Composable
internal fun TaskActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    destructive: Boolean = false,
) {
    Row(Modifier.fillMaxWidth().fluxPress(onClick).padding(horizontal = 18.dp, vertical = 13.dp), verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = if (destructive) FluxPalette.danger else FluxPalette.textSecondary)
        Spacer(Modifier.width(16.dp))
        Text(label, modifier = Modifier.weight(1f), fontSize = 15.sp, lineHeight = 20.sp, color = if (destructive) FluxPalette.danger else FluxPalette.textPrimary)
    }
}
