package dev.kdown.android.ui.newtask

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.i18n.*

@Composable
internal fun NewTaskDialog(
    defaultOutputPath: String,
    credentialReferences: List<String>,
    hlsVariants: List<HlsVariantOption>,
    hlsAudioRenditions: List<HlsAudioOption>,
    hlsVariantsSource: String?,
    hlsVariantsLoading: Boolean,
    hlsVariantsError: String?,
    onLoadHlsVariants: (String) -> Unit,
    torrentMetadataLoading: Boolean,
    torrentMetadataError: String?,
    newTaskSubmitting: Boolean,
    newTaskError: String?,
    onSourceChanged: () -> Unit,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String, String?, String, Int?, Int?, Boolean) -> Unit,
    initialSource: String? = null,
) {
    var source by rememberSaveable(initialSource) { mutableStateOf(initialSource.orEmpty()) }
    var fileName by rememberSaveable { mutableStateOf("") }
    var credentialRef by rememberSaveable { mutableStateOf<String?>(null) }
    var variant by rememberSaveable(source) { mutableStateOf<Int?>(null) }
    var audio by rememberSaveable(source) { mutableStateOf<Int?>(null) }
    var keepTs by rememberSaveable { mutableStateOf(false) }
    var showScanner by rememberSaveable { mutableStateOf(false) }
    val clipboard = LocalClipboardManager.current
    val protocol = remember(source) { source.trim().takeIf(String::isNotEmpty)?.let(ProtocolDetector::detect) ?: "unknown" }
    val sourceError = downloadSourceIssue(source.trim(), protocol)
    val busy = newTaskSubmitting || torrentMetadataLoading
    val currentHls = hlsVariantsSource == source.trim()
    val error = torrentMetadataError ?: newTaskError ?: sourceError?.takeIf { source.isNotBlank() }
    FluxDialog(
        title = tr(Str.NewDownload), onDismiss = onDismiss, dismissEnabled = !newTaskSubmitting || torrentMetadataLoading,
        actionSlots = 2,
        actions = {
            IconButton(onClick = {
                clipboard.getText()?.text?.trim()?.takeIf(String::isNotEmpty)?.let { source = it; onSourceChanged() }
            }, enabled = !busy) { Icon(Icons.Outlined.ContentPaste, tr(Str.ReadClipboard), Modifier.size(20.dp), tint = FluxPalette.textSecondary) }
            IconButton(onClick = { showScanner = true }, enabled = !busy) {
                Icon(Icons.Outlined.QrCodeScanner, tr(Str.ScanQr), Modifier.size(20.dp), tint = FluxPalette.textSecondary)
            }
        },
        footer = {
            Button(
                onClick = {
                    if (sourceError == null && !busy) onConfirm(source.trim(), fileName, defaultOutputPath, credentialRef, "",
                        variant.takeIf { protocol == "m3u8" }, audio.takeIf { protocol == "m3u8" }, keepTs && protocol == "m3u8")
                },
                enabled = sourceError == null && !busy,
                modifier = Modifier.fillMaxWidth().height(48.dp), shape = CircleShape,
            ) {
                if (busy) CircularProgressIndicator(Modifier.size(17.dp), strokeWidth = 2.dp, color = MaterialTheme.colorScheme.onPrimary)
                else Icon(Icons.Outlined.ArrowDownward, null, Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(tr(if (torrentMetadataLoading) Str.LoadingManifest else if (newTaskSubmitting) Str.CreatingTask else Str.StartDownload), fontSize = 15.sp)
            }
        },
    ) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            FluxField(tr(Str.FieldLink), source, { source = it; onSourceChanged() }, lines = 5, enabled = !busy,
                placeholder = "https:// · magnet: · ftp:// · …")
            if (source.isNotBlank() && sourceError == null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Link, null, Modifier.size(16.dp), tint = FluxPalette.accent)
                    Spacer(Modifier.width(6.dp))
                    Text(protocolLabelFor(source), fontSize = 13.sp, color = FluxPalette.accentStrong)
                }
            }
            error?.let {
                FluxError(tr(if (torrentMetadataError != null) Str.TorrentManifestFailed else Str.CannotCreateTask), it)
            }
            FluxField(tr(Str.FieldFileName), fileName, { fileName = it }, lines = 4, enabled = !busy, placeholder = tr(Str.AutomaticFileName))
            if (credentialReferences.isNotEmpty() && supportsCredentialProtocol(protocol)) {
                ChoiceMenu(tr(Str.FieldCredentialRefOptional), credentialRef ?: tr(Str.UseNoCredential), !busy,
                    listOf(null to tr(Str.UseNoCredential)) + credentialReferences.map { it to it }) { credentialRef = it }
            }
            if (protocol == "m3u8") {
                OutlinedButton(onClick = { onLoadHlsVariants(source) }, enabled = !busy && !hlsVariantsLoading,
                    modifier = Modifier.fillMaxWidth(), shape = CircleShape) {
                    Icon(Icons.Outlined.Tune, null, Modifier.size(17.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(tr(if (hlsVariantsLoading) Str.ReadingHlsVariants else Str.ReadHlsVariants), fontSize = 15.sp)
                }
                if (currentHls) {
                    hlsVariantsError?.let { FluxError(tr(Str.CannotCreateTask), it) }
                    if (hlsVariants.isNotEmpty()) {
                        val choices = listOf(null to tr(Str.DefaultChoice)) + hlsVariants.map {
                            it.index to listOfNotNull(it.resolution, it.bandwidth.takeIf { size -> size > 0 }?.let { size -> "${size / 1000} kbps" })
                                .joinToString(" · ").ifBlank { "#${it.index}" }
                        }
                        ChoiceMenu(tr(Str.VideoQuality), choices.firstOrNull { it.first == variant }?.second.orEmpty(), !busy, choices) { variant = it }
                    }
                    if (hlsAudioRenditions.isNotEmpty()) {
                        val choices = listOf(null to tr(Str.DefaultChoice)) + hlsAudioRenditions.map {
                            it.index to listOfNotNull(it.name, it.language, it.channels).joinToString(" · ")
                        }
                        ChoiceMenu(tr(Str.AudioTrack), choices.firstOrNull { it.first == audio }?.second.orEmpty(), !busy, choices) { audio = it }
                    }
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(keepTs, { keepTs = it }, enabled = !busy)
                    Text(tr(Str.KeepTransportStream), fontSize = 13.sp, color = FluxPalette.textSecondary)
                }
            }
            if (torrentMetadataLoading) {
                LinearProgressIndicator(Modifier.fillMaxWidth().height(2.dp))
                Text(tr(Str.LoadingManifestHint), fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.textSecondary)
            }
        }
    }
    FluxModalHost(Unit.takeIf { showScanner }) { QrScannerDialog(onDismiss = { showScanner = false }, onResult = { source = it; onSourceChanged(); showScanner = false }) }
}

@Composable
private fun <T> ChoiceMenu(label: String, value: String, enabled: Boolean, options: List<Pair<T, String>>, onSelect: (T) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, fontSize = 13.sp, color = FluxPalette.textSecondary)
        Box {
            Row(Modifier.fillMaxWidth().background(FluxPalette.background, CircleShape)
                .fluxPress({ expanded = true }, enabled).padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(value, Modifier.weight(1f), fontSize = 16.sp, lineHeight = 21.sp, color = FluxPalette.textPrimary)
                Icon(Icons.Outlined.ExpandMore, null, Modifier.size(18.dp), tint = FluxPalette.textMuted)
            }
            DropdownMenu(expanded, { expanded = false }) {
                options.forEach { (key, title) ->
                    DropdownMenuItem(text = { Text(title, fontSize = 13.sp) }, onClick = { expanded = false; onSelect(key) })
                }
            }
        }
    }
}
