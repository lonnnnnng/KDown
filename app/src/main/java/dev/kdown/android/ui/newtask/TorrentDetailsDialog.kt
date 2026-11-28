package dev.kdown.android.ui.newtask

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.i18n.*

@Composable
internal fun TorrentDetailsDialog(selection: TorrentSelection, onDismiss: () -> Unit,
    onOpenFile: ((TorrentFileSelection) -> Unit)?, onShareFile: ((TorrentFileSelection) -> Unit)?) {
    FluxDialog(tr(Str.ResourceDetails), onDismiss, expanded = true, footer = {
        OutlinedButton(onDismiss, Modifier.fillMaxWidth().height(44.dp), shape = androidx.compose.foundation.shape.CircleShape) { Text(tr(Str.Close), fontSize = 13.sp) }
    }) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.Top) {
            FileSymbol(selection.directoryName, folder = true)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(selection.directoryName, fontSize = 17.sp, lineHeight = 22.sp, color = FluxPalette.textPrimary)
                Text("${tr(Str.ConfirmedFiles, selection.files.size)}  ·  ${formatBytes(selection.files.sumOf { it.size })}", fontSize = 13.sp, color = FluxPalette.textMuted)
            }
        }
        HorizontalDivider(color = FluxPalette.border)
        LazyColumn(Modifier.weight(1f)) {
            items(selection.files, key = { it.index }) { file ->
                Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        FileSymbol(file.name)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(file.path, Modifier.then(if (onOpenFile == null) Modifier else Modifier.clickable { onOpenFile(file) }),
                                fontSize = 16.sp, lineHeight = 22.sp, color = FluxPalette.textPrimary)
                            Text("${file.name.substringAfterLast('.', tr(Str.FileWord)).uppercase()}  ·  ${formatBytes(file.size)}", fontSize = 13.sp, color = FluxPalette.textMuted)
                        }
                    }
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(file.progressBytes?.let { "${formatBytes(it)} / ${formatBytes(file.size)}" } ?: tr(Str.DownloadedUnknown),
                            Modifier.weight(1f), fontSize = 13.sp, color = FluxPalette.textSecondary)
                        onOpenFile?.let { open -> IconButton({ open(file) }, Modifier.size(40.dp)) {
                            Icon(Icons.AutoMirrored.Outlined.OpenInNew, tr(Str.OpenNamed, file.name), Modifier.size(18.dp), tint = FluxPalette.accentStrong)
                        } }
                        onShareFile?.let { share -> IconButton({ share(file) }, Modifier.size(40.dp)) {
                            Icon(Icons.Outlined.Share, tr(Str.ShareNamed, file.name), Modifier.size(18.dp), tint = FluxPalette.textSecondary)
                        } }
                    }
                    file.progressBytes?.takeIf { file.size > 0L }?.let { progress ->
                        LinearProgressIndicator(progress = { (progress.toDouble() / file.size).coerceIn(0.0, 1.0).toFloat() },
                            modifier = Modifier.fillMaxWidth().height(3.dp), color = FluxPalette.accent, trackColor = FluxPalette.surfaceMuted)
                    }
                }
                HorizontalDivider(color = FluxPalette.border.copy(alpha = 0.6f))
            }
        }
    }
}
