package dev.kdown.android.ui.settings
import dev.kdown.android.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.queue.*
import dev.kdown.android.ui.settings.*
import dev.kdown.android.ui.newtask.*

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Key
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SystemUpdateAlt
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Surface
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.platform.formatOutputLocation
import dev.kdown.android.viewmodel.NativeUiState
import dev.kdown.android.viewmodel.*
import dev.kdown.android.ui.i18n.*
import androidx.compose.material.icons.outlined.Language

@Composable
internal fun SettingsScreen(
    state: NativeUiState,
    model: NativeViewModel,
    onChooseOutputDirectory: () -> Unit,
    onChooseKnownHosts: () -> Unit,
    bottomContentPadding: androidx.compose.ui.unit.Dp = 112.dp,
) {
    val context = LocalContext.current
    var settings by remember(state.settings) { mutableStateOf(state.settings) }
    // 系统通知开关可能被用户在系统设置里关掉，因此每次重组都重新读一次，而不是只在启动时读。
    val notificationsEnabled = androidx.core.app.NotificationManagerCompat.from(context).areNotificationsEnabled()
    var showCredentialEditor by rememberSaveable { mutableStateOf(false) }
    var credentialToDelete by rememberSaveable { mutableStateOf<String?>(null) }
    fun updateSettings(next: KotlinSettings) {
        settings = next
        model.saveSettingsDraft(next)
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 16.dp, end = 16.dp, bottom = bottomContentPadding),
    ) {
        item {
            Row(Modifier.fillMaxWidth().height(72.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(tr(Str.TabSettings), fontSize = 24.sp, fontWeight = FontWeight.Normal, color = FluxPalette.textPrimary)
            }
            FluxGroup {
                    SettingsCompactRow(
                        icon = Icons.Outlined.FolderOpen,
                        title = tr(Str.OutputLocation),
                        subtitle = formatOutputLocation(context, settings.outputPath),
                        onClick = onChooseOutputDirectory,
                        trailing = {
                            IconButton(onClick = onChooseOutputDirectory, modifier = Modifier.size(38.dp)) {
                                Icon(Icons.Outlined.FolderOpen, contentDescription = tr(Str.ChooseSystemDir), tint = FluxPalette.textStrong, modifier = Modifier.size(18.dp))
                            }
                        },
                    )
                    Box(Modifier.padding(start = 16.dp, end = 16.dp, top = 0.dp, bottom = 16.dp)) {
                        StorageStatsPanel(
                            stats = state.storageStats,
                            loading = state.storageLoading,
                            unavailable = state.storageUnavailable,
                        )
                    }
            }
            SettingsGroupTitle(tr(Str.DownloadSettings), Icons.Outlined.Download)
            FluxGroup {
                    SettingsValueRow(Icons.Outlined.Download, tr(Str.MaxConcurrency), tr(Str.MaxConcurrencyHint), settings.concurrency, tr(Str.UnitCount)) { updateSettings(settings.copy(concurrency = it)) }
                    SettingsDivider()
                    SettingsValueRow(Icons.Outlined.Settings, tr(Str.MaxThreads), tr(Str.MaxThreadsHint), settings.threads, tr(Str.UnitThreads)) { updateSettings(settings.copy(threads = it)) }
                    SettingsDivider()
                    SettingsValueRow(Icons.Outlined.Replay, tr(Str.RetryAttempts), tr(Str.RetryAttemptsHint), settings.retries, tr(Str.UnitTimes)) { updateSettings(settings.copy(retries = it)) }
                    SettingsDivider()
                    SettingsValueRow(Icons.Outlined.Speed, tr(Str.SpeedLimit), tr(Str.SpeedLimitHint), settings.speedLimit, "", placeholder = tr(Str.Unlimited)) { updateSettings(settings.copy(speedLimit = it)) }

                    // 作者: long
                    // S1/S2：网络与通知属于运行策略，紧跟下载参数，避免用户为了“少耗流量/要提醒”翻到页面底部。
                    SettingsDivider()
                    SettingsSwitchRow(
                        icon = Icons.Outlined.Wifi,
                        title = tr(Str.WifiOnly),
                        subtitle = tr(Str.WifiOnlyHint),
                        checked = settings.wifiOnly,
                    ) { updateSettings(settings.copy(wifiOnly = it)) }
                    SettingsDivider()
                    SettingsSwitchRow(
                        icon = Icons.Outlined.Notifications,
                        title = tr(Str.NotifyOnComplete),
                        subtitle = if (notificationsEnabled) tr(Str.NotifyOnCompleteHint) else tr(Str.NotifyPermissionMissing),
                        checked = settings.notifyOnComplete,
                    ) { updateSettings(settings.copy(notifyOnComplete = it)) }
                    if (!notificationsEnabled) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(start = 42.dp, end = 10.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                tr(Str.NotificationsDisabled),
                                fontSize = 10.5.sp,
                                color = FluxPalette.warning,
                                modifier = Modifier.weight(1f),
                            )
                            TextButton(onClick = { model.requestNotificationPermission() }) {
                                Text(tr(Str.GoEnable), fontSize = 11.5.sp, color = FluxPalette.accentStrong)
                            }
                        }
                    }

                    // 作者: long
                    // S5：剪贴板识别涉及隐私，开关放在“交互”位置而不是网络区域，方便用户随时关掉。
            }
            SettingsGroupTitle(tr(Str.GeneralSettings), Icons.Outlined.Settings)
            FluxGroup {
                    SettingsSwitchRow(
                        icon = Icons.Outlined.ContentPaste,
                        title = tr(Str.ClipboardPrompt),
                        subtitle = tr(Str.ClipboardPromptHint),
                        checked = settings.clipboardPrompt,
                    ) { updateSettings(settings.copy(clipboardPrompt = it)) }

                    // 作者: long
                    // S3 主题：三态（跟随系统/浅色/深色），选择后立即落盘并重组整棵树。
                    SettingsDivider()
                    SettingsChoiceRow(
                        icon = Icons.Outlined.Palette,
                        title = tr(Str.Theme),
                        subtitle = tr(Str.ThemeHint),
                        currentLabel = when (settings.theme) {
                            KotlinSettings.THEME_LIGHT -> tr(Str.ThemeLight)
                            KotlinSettings.THEME_DARK -> tr(Str.ThemeDark)
                            else -> tr(Str.ThemeSystem)
                        },
                        options = listOf(
                            KotlinSettings.THEME_SYSTEM to tr(Str.ThemeSystem),
                            KotlinSettings.THEME_LIGHT to tr(Str.ThemeLight),
                            KotlinSettings.THEME_DARK to tr(Str.ThemeDark),
                        ),
                        onSelect = { updateSettings(settings.copy(theme = it)) },
                    )

                    // 作者: long
                    // S4 语言：中英文双语，切换后立即落盘（CompositionLocal 更新触发整棵界面重组）。
                    SettingsDivider()
                    SettingsChoiceRow(
                        icon = Icons.Outlined.Language,
                        title = tr(Str.Language),
                        subtitle = tr(Str.LanguageHint),
                        currentLabel = when (settings.language) {
                            KotlinSettings.LANGUAGE_EN -> tr(Str.LanguageEn)
                            else -> tr(Str.LanguageZh)
                        },
                        options = listOf(
                            KotlinSettings.LANGUAGE_ZH to tr(Str.LanguageZh),
                            KotlinSettings.LANGUAGE_EN to tr(Str.LanguageEn),
                        ),
                        onSelect = { updateSettings(settings.copy(language = it)) },
                    )

                    // 作者: long
                    // 凭据和信任主机位于独立安全分组，首屏优先保留高频下载设置。
            }
            SettingsGroupTitle(tr(Str.SecuritySettings), Icons.Outlined.Security)
            FluxGroup {
                    SettingsCompactRow(
                        icon = Icons.Outlined.Key,
                        title = tr(Str.Credentials),
                        subtitle = if (state.credentialReferences.isEmpty()) tr(Str.CredentialsHintEmpty) else tr(Str.SavedCredentialsCount, state.credentialReferences.size),
                        trailing = {
                            IconButton(onClick = { showCredentialEditor = true }, modifier = Modifier.size(38.dp)) {
                                Icon(Icons.Outlined.Add, contentDescription = tr(Str.AddCredential), tint = FluxPalette.accentStrong, modifier = Modifier.size(18.dp))
                            }
                        },
                    )
                    state.credentialReferences.forEach { reference ->
                        Row(Modifier.fillMaxWidth().padding(start = 42.dp, end = 10.dp, top = 1.dp, bottom = 1.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Security, contentDescription = null, tint = FluxPalette.accent, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(reference, modifier = Modifier.weight(1f), fontSize = 10.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            IconButton(onClick = { credentialToDelete = reference }, modifier = Modifier.size(30.dp)) {
                                Icon(Icons.Outlined.DeleteOutline, contentDescription = tr(Str.DeleteCredential), tint = FluxPalette.danger, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                    SettingsDivider()
                    SettingsCompactRow(
                        icon = Icons.Outlined.Security,
                        title = tr(Str.SftpKnownHosts),
                        subtitle = if (settings.sftpKnownHostsPath.isBlank()) tr(Str.SftpKnownHostsUnset) else tr(Str.SftpKnownHostsSet),
                        trailing = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = onChooseKnownHosts, modifier = Modifier.size(34.dp)) {
                                    Icon(Icons.Outlined.FolderOpen, contentDescription = tr(Str.ImportKnownHosts), tint = FluxPalette.accentStrong, modifier = Modifier.size(17.dp))
                                }
                                if (settings.sftpKnownHostsPath.isNotBlank()) {
                                    IconButton(onClick = { model.clearSftpKnownHosts() }, modifier = Modifier.size(34.dp)) {
                                        Icon(Icons.Outlined.DeleteOutline, contentDescription = tr(Str.ClearKnownHosts), tint = FluxPalette.danger, modifier = Modifier.size(17.dp))
                                    }
                                }
                            }
                        },
                    )
            }
            SettingsGroupTitle(tr(Str.AboutSettings), Icons.Outlined.Info)
            FluxGroup {
                    SettingsCompactRow(
                        icon = Icons.Outlined.Info,
                        title = tr(Str.CurrentVersion),
                        subtitle = "v$KOTLIN_APP_VERSION · Rust ${state.rustVersion}",
                        onClick = { if (!state.updateChecking) model.checkForUpdates() },
                        trailing = {
                            if (state.updateChecking) {
                                androidx.compose.material3.CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            } else {
                                IconButton(onClick = model::checkForUpdates, modifier = Modifier.size(38.dp)) {
                                    Icon(Icons.Outlined.SystemUpdateAlt, contentDescription = tr(Str.CheckUpdate), tint = FluxPalette.accentStrong, modifier = Modifier.size(17.dp))
                                }
                            }
                        },
                    )
            }
        }
    }

    FluxModalHost(Unit.takeIf { showCredentialEditor }) {
        CredentialEditorDialog(
            onDismiss = { showCredentialEditor = false },
            onSave = { reference, credential ->
                showCredentialEditor = false
                model.saveCredential(reference, credential)
            },
        )
    }
    credentialToDelete?.let { reference ->
        AlertDialog(
            onDismissRequest = { credentialToDelete = null },
            title = { Text(tr(Str.DeleteCredential), fontSize = 16.sp) },
            text = { Text(tr(Str.DeleteCredentialMessage, reference), fontSize = 13.sp) },
            confirmButton = {
                TextButton(onClick = { credentialToDelete = null; model.deleteCredential(reference) }) { Text(tr(Str.Delete)) }
            },
            dismissButton = { TextButton(onClick = { credentialToDelete = null }) { Text(tr(Str.Cancel)) } },
        )
    }
}
