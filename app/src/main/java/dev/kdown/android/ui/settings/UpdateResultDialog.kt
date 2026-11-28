package dev.kdown.android.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.KOTLIN_APP_VERSION
import dev.kdown.android.platform.AndroidUpdateReport
import dev.kdown.android.ui.*
import dev.kdown.android.ui.i18n.*

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun UpdateResultDialog(report: AndroidUpdateReport?, error: String? = null, onDismiss: () -> Unit,
    onDownload: (() -> Unit)?, onOpenRelease: () -> Unit) {
    FluxDialog(
        title = when {
            error != null -> tr(Str.UpdateCheckFailed)
            report?.hasUpdate == true -> tr(Str.UpdateFound, report.latestVersion)
            else -> tr(Str.UpToDate)
        }, onDismiss,
        modifier = Modifier.height((LocalConfiguration.current.screenHeightDp * 0.72f).dp),
        footer = {
            FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onOpenRelease) { Text(tr(Str.OpenDownloadPage), fontSize = 12.sp) }
                if (report?.hasUpdate == true && onDownload != null) Button(onDownload, shape = androidx.compose.foundation.shape.CircleShape) {
                    Text(tr(Str.DownloadUpdate), fontSize = 12.sp)
                }
                TextButton(onDismiss) { Text(tr(Str.Confirm), fontSize = 12.sp) }
            }
        },
    ) {
        Column(Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(tr(Str.CurrentVersionLabel, report?.currentVersion ?: KOTLIN_APP_VERSION), fontSize = 12.sp, color = FluxPalette.textMuted)
            error?.let { FluxError(tr(Str.UpdateCheckFailed), it) }
            report?.releaseNotes?.takeIf(String::isNotBlank)?.let { notes ->
                Text(tr(Str.UpdateNotes), fontSize = 14.sp, color = FluxPalette.textPrimary)
                SelectionContainer {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        // 作者: long；发布说明以正文层级呈现，Markdown 标题符与代码引号不应抢占移动弹框的阅读空间。
                        notes.lines().filter { it.isNotBlank() }.forEach { line ->
                            val heading = line.trimStart().startsWith('#')
                            val text = line.trim().trimStart('#').trim().replace("`", "")
                            Text(text, fontSize = if (heading) 14.sp else 12.sp, lineHeight = 20.sp,
                                color = if (heading) FluxPalette.textPrimary else FluxPalette.textSecondary)
                        }
                    }
                }
            }
        }
    }
}
