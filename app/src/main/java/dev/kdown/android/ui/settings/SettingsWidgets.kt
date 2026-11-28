package dev.kdown.android.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import dev.kdown.android.data.formatBytes
import dev.kdown.android.platform.AndroidStorageStats
import dev.kdown.android.ui.*
import dev.kdown.android.ui.i18n.*

@Composable
internal fun StorageStatsPanel(stats: AndroidStorageStats?, loading: Boolean, unavailable: Boolean) {
    // 作者: long；统计区读取前后保持相同高度，异步容量信息不能把后面的输入框推走。
    Column(Modifier.fillMaxWidth().heightIn(min = 90.dp).background(FluxPalette.surfaceMutedAlt, ContinuousShape(20.dp)).padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (stats == null || unavailable) {
            if (loading) {
                FluxSkeleton(Modifier.fillMaxWidth().height(4.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    repeat(3) { Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        FluxSkeleton(Modifier.size(64.dp, 18.dp)); FluxSkeleton(Modifier.size(34.dp, 12.dp))
                    } }
                }
            } else Text(tr(Str.CannotReadSize), fontSize = 11.sp, color = FluxPalette.textMuted)
        } else {
            LinearProgressIndicator(
                progress = { (stats.usedBytes.toDouble() / stats.totalBytes.coerceAtLeast(1)).toFloat() },
                modifier = Modifier.fillMaxWidth().height(3.dp), color = FluxPalette.accent,
                trackColor = FluxPalette.surfaceMuted,
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                StorageStatItem(tr(Str.StorageTotal), formatBytes(stats.totalBytes))
                StorageStatItem(tr(Str.StorageUsed), formatBytes(stats.usedBytes))
                StorageStatItem(tr(Str.StorageFree), formatBytes(stats.freeBytes))
            }
        }
    }
}

@Composable
internal fun StorageStatItem(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(value, fontSize = 17.sp, lineHeight = 22.sp, color = FluxPalette.textPrimary)
        Text(label, fontSize = 12.sp, lineHeight = 16.sp, color = FluxPalette.textMuted)
    }
}

@Composable
internal fun SettingsCompactRow(
    icon: ImageVector, title: String, subtitle: String,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    trailing: @Composable () -> Unit,
) {
    Row(
        modifier.fillMaxWidth().then(if (onClick == null) Modifier else Modifier.fluxPress(onClick))
            .heightIn(min = 66.dp).padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, null, Modifier.size(22.dp), tint = FluxPalette.textSecondary)
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, fontSize = 16.sp, lineHeight = 21.sp, color = FluxPalette.textPrimary)
            Text(subtitle, fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.textMuted)
        }
        Spacer(Modifier.width(12.dp))
        trailing()
    }
}

@Composable
internal fun SettingsValueRow(
    icon: ImageVector, title: String, subtitle: String, value: String, suffix: String,
    placeholder: String = "", onValueChange: (String) -> Unit,
) {
    SettingsCompactRow(icon, title, subtitle) {
        Row(Modifier.width(84.dp).heightIn(min = 42.dp).background(FluxPalette.surfaceMutedAlt, CircleShape)
            .padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            BasicTextField(
                value, onValueChange,
                modifier = Modifier.weight(1f).semantics { contentDescription = title }.padding(vertical = 10.dp), singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = if (suffix.isBlank()) KeyboardType.Decimal else KeyboardType.Number),
                textStyle = TextStyle(fontSize = 16.sp, textAlign = TextAlign.End, color = FluxPalette.textPrimary),
                cursorBrush = SolidColor(FluxPalette.accent),
                decorationBox = { input ->
                    Box(contentAlignment = Alignment.CenterEnd) {
                        if (value.isEmpty()) Text(placeholder, fontSize = 13.sp, color = FluxPalette.textMuted)
                        input()
                    }
                },
            )
            if (suffix.isNotBlank()) {
                Spacer(Modifier.width(6.dp))
                Text(suffix, fontSize = 12.sp, color = FluxPalette.textMuted)
            }
        }
    }
}

@Composable
internal fun SettingsGroupTitle(title: String, icon: ImageVector) {
    Text(title, Modifier.fillMaxWidth().padding(start = 16.dp, top = 24.dp, bottom = 8.dp),
        fontSize = 13.sp, lineHeight = 18.sp, color = FluxPalette.textSecondary)
}

@Composable
internal fun SettingsDivider() { HorizontalDivider(Modifier.padding(start = 58.dp, end = 16.dp), color = FluxPalette.border.copy(alpha = 0.55f), thickness = 0.5.dp) }

@Composable
internal fun SettingsSwitchRow(icon: ImageVector, title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    // 作者: long；整行与开关共用同一状态入口，点击标题也能操作，Switch 自身消费点击避免父层重复切换。
    SettingsCompactRow(icon, title, subtitle, onClick = { onCheckedChange(!checked) }) {
        Switch(checked, onCheckedChange, modifier = Modifier.size(48.dp, 32.dp), colors = SwitchDefaults.colors(
            checkedThumbColor = FluxPalette.surfaceCard, checkedTrackColor = FluxPalette.accent,
            checkedBorderColor = FluxPalette.accent, uncheckedThumbColor = FluxPalette.textMuted,
            uncheckedTrackColor = FluxPalette.surfaceMuted, uncheckedBorderColor = FluxPalette.surfaceMuted,
        ))
    }
}

@Composable
internal fun SettingsChoiceRow(
    icon: ImageVector, title: String, subtitle: String, currentLabel: String,
    options: List<Pair<String, String>>, onSelect: (String) -> Unit,
) {
    var showDialog by remember { mutableStateOf(false) }
    var origin by remember { mutableStateOf<Rect?>(null) }
    SettingsCompactRow(icon, title, subtitle, onClick = { showDialog = true }, modifier = Modifier.onGloballyPositioned { origin = it.boundsInWindow() }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(currentLabel, fontSize = 15.sp, lineHeight = 20.sp, color = FluxPalette.textSecondary)
            Icon(Icons.Default.ChevronRight, tr(Str.ChooseTitle, title), Modifier.size(20.dp), tint = FluxPalette.textMuted)
        }
    }
    FluxModalHost(Unit.takeIf { showDialog }, origin) { FluxDialog(title, onDismiss = { showDialog = false }, anchored = true) {
        Column(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            options.forEach { (value, label) ->
                Row(Modifier.fillMaxWidth().heightIn(min = 48.dp).fluxPress({ showDialog = false; onSelect(value) }).padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(label, Modifier.weight(1f), fontSize = 15.sp, lineHeight = 20.sp, color = FluxPalette.textPrimary)
                    if (label == currentLabel) Icon(Icons.Default.Check, null, Modifier.size(20.dp), tint = FluxPalette.accent)
                }
            }
        }
    } }
}
