package dev.kdown.android.ui.newtask

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.i18n.*

@Composable
internal fun TorrentSelectionDialog(
    selection: TorrentSelection, isConfirming: Boolean, error: String?, onDismiss: () -> Unit, onConfirm: (Set<Int>) -> Unit,
) {
    var selected by remember(selection.files) { mutableStateOf(selection.files.map { it.index }.toSet()) }
    FluxDialog(tr(Str.ResourceDetails), onDismiss, expanded = true, dismissEnabled = !isConfirming,
        footer = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(tr(Str.SelectFilesTitle, selected.size, selection.files.size), fontSize = 13.sp, color = FluxPalette.textSecondary)
                    Text(formatBytes(selection.files.filter { it.index in selected }.sumOf { it.size }), fontSize = 13.sp, color = FluxPalette.textPrimary)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onDismiss, enabled = !isConfirming, modifier = Modifier.height(46.dp), shape = androidx.compose.foundation.shape.CircleShape) { Text(tr(Str.Cancel), fontSize = 13.sp) }
                    Button({ onConfirm(selected) }, enabled = selected.isNotEmpty() && !isConfirming,
                        modifier = Modifier.weight(1f).height(46.dp), shape = androidx.compose.foundation.shape.CircleShape) {
                        if (isConfirming) { CircularProgressIndicator(Modifier.size(16.dp), strokeWidth = 2.dp); Spacer(Modifier.width(8.dp)) }
                        Text(tr(Str.ConfirmAndAdd), fontSize = 13.sp)
                    }
                }
            }
        },
    ) {
        Row(Modifier.padding(horizontal = 20.dp, vertical = 20.dp), verticalAlignment = Alignment.Top) {
            FileSymbol(selection.directoryName, folder = true)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(selection.directoryName, fontSize = 17.sp, lineHeight = 22.sp, color = FluxPalette.textPrimary)
                Text(formatBytes(selection.files.sumOf { it.size }), fontSize = 13.sp, color = FluxPalette.textMuted)
            }
        }
        error?.let { Box(Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) { FluxError(tr(Str.CannotCreateTask), it) } }
        Row(Modifier.fillMaxWidth().clickable(enabled = !isConfirming) {
            selected = if (selected.size == selection.files.size) emptySet() else selection.files.map { it.index }.toSet()
        }.padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(selected.size == selection.files.size, enabled = !isConfirming, onCheckedChange = { checked ->
                selected = if (checked) selection.files.map { it.index }.toSet() else emptySet()
            })
            Text(tr(Str.FilterAll), fontSize = 13.sp, color = FluxPalette.textSecondary)
        }
        HorizontalDivider(color = FluxPalette.border)
        LazyColumn(Modifier.weight(1f)) {
            items(selection.files, key = { it.index }) { file ->
                val checked = file.index in selected
                Row(Modifier.fillMaxWidth().clickable(enabled = !isConfirming) {
                    selected = if (checked) selected - file.index else selected + file.index
                }.padding(start = 10.dp, end = 20.dp, top = 12.dp, bottom = 12.dp), verticalAlignment = Alignment.Top) {
                    Checkbox(checked, enabled = !isConfirming, onCheckedChange = { value -> selected = if (value) selected + file.index else selected - file.index })
                    Spacer(Modifier.width(6.dp))
                    Column(Modifier.weight(1f).padding(top = 6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(file.path, fontSize = 16.sp, lineHeight = 22.sp, color = FluxPalette.textPrimary)
                        Text("${file.name.substringAfterLast('.', tr(Str.FileWord)).uppercase()}  ·  ${formatBytes(file.size)}", fontSize = 13.sp, color = FluxPalette.textMuted)
                    }
                }
                HorizontalDivider(Modifier.padding(start = 64.dp), color = FluxPalette.border.copy(alpha = 0.6f))
            }
        }
    }
}
