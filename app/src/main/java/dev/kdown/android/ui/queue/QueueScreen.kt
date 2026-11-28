package dev.kdown.android.ui.queue
import dev.kdown.android.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.queue.*
import dev.kdown.android.ui.settings.*
import dev.kdown.android.ui.newtask.*

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ime
import androidx.activity.compose.BackHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.viewmodel.NativeUiState
import dev.kdown.android.viewmodel.*
import dev.kdown.android.ui.i18n.*

internal enum class AndroidQueueFilter(val key: String) {
    All(KotlinSettings.FILTER_ALL),
    Unfinished(KotlinSettings.FILTER_UNFINISHED),
    Ended(KotlinSettings.FILTER_ENDED),
    Failed(KotlinSettings.FILTER_FAILED),
    ;

    companion object {
        fun fromKey(key: String?): AndroidQueueFilter =
            entries.firstOrNull { it.key == key } ?: All
    }
}

@Composable
internal fun QueueScreen(state: NativeUiState, model: NativeViewModel, onTaskOrigin: (Rect) -> Unit = {}, bottomContentPadding: androidx.compose.ui.unit.Dp = 112.dp) {
    // 作者: long
    // S6 筛选条件存在设置快照里（落盘），不再用 rememberSaveable，
    // 这样进程被杀后重启仍能回到上次的筛选页。
    val selectedFilter = AndroidQueueFilter.fromKey(state.settings.queueFilter)
    var confirmClearFinished by rememberSaveable { mutableStateOf(false) }
    var query by rememberSaveable { mutableStateOf("") }
    var searchFocused by remember { mutableStateOf(false) }
    val focus = LocalFocusManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    val keyboardVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0
    fun cancelSearch() { query = ""; focus.clearFocus(); keyboard?.hide() }
    // 作者: long；搜索返回先收键盘，再退出搜索，不能直接触发一级页面退出确认。
    BackHandler(searchFocused || query.isNotEmpty()) {
        if (keyboardVisible) keyboard?.hide() else cancelSearch()
    }
    val finishedCount = state.tasks.count { it.state == "finished" || it.state == "handed-off" }
    val visibleTasks = state.tasks.filter { task ->
        (query.isBlank() || task.displayName.contains(query.trim(), ignoreCase = true) || task.source.contains(query.trim(), ignoreCase = true)) && when (selectedFilter) {
            AndroidQueueFilter.All -> true
            AndroidQueueFilter.Unfinished -> task.state in setOf("running", "queued", "paused")
            AndroidQueueFilter.Ended -> task.state in setOf("finished", "handed-off")
            AndroidQueueFilter.Failed -> task.state == "failed"
        }
    }
    val listState = rememberLazyListState()
    var previousFirstId by rememberSaveable { mutableStateOf(state.tasks.firstOrNull()?.id) }
    val firstId = state.tasks.firstOrNull()?.id
    LaunchedEffect(firstId) {
        // 作者: long；新建任务插入队首时重置旧行的像素偏移，保证新卡片完整出现；每秒进度刷新不改变滚动位置。
        if (firstId != null && firstId != previousFirstId && visibleTasks.firstOrNull()?.id == firstId) {
            listState.scrollToItem(0)
        }
        previousFirstId = firstId
    }
    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 24.dp, end = 16.dp).height(72.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Text(androidx.compose.ui.res.stringResource(R.string.app_name), fontSize = 24.sp, fontWeight = FontWeight.Normal, color = FluxPalette.textPrimary)
            }
            IconButton(
                onClick = { confirmClearFinished = true },
                enabled = finishedCount > 0,
                modifier = Modifier.size(44.dp).background(FluxPalette.surfaceCard, CircleShape),
            ) {
                Icon(
                    Icons.Outlined.DeleteSweep,
                    contentDescription = tr(Str.ClearFinished),
                    tint = if (finishedCount > 0) FluxPalette.textStrong else FluxPalette.iconDisabled,
                    modifier = Modifier.size(19.dp),
                )
            }
        }
        val searchLabel = tr(Str.SearchDownloads)
        Row(Modifier.padding(horizontal = 16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Row(Modifier.weight(1f).height(44.dp).background(FluxPalette.surfaceCard, CircleShape).padding(start = 12.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.Search, null, Modifier.size(20.dp), tint = FluxPalette.textMuted)
            Spacer(Modifier.width(10.dp))
            BasicTextField(query, { query = it }, Modifier.weight(1f).onFocusChanged { searchFocused = it.isFocused }.semantics { contentDescription = searchLabel }, singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(color = FluxPalette.textPrimary, fontSize = 16.sp),
                cursorBrush = SolidColor(FluxPalette.accent), decorationBox = { input ->
                    Box { if (query.isEmpty()) Text(searchLabel, fontSize = 16.sp, color = FluxPalette.textMuted); input() }
                })
            if (query.isNotEmpty()) IconButton({ query = "" }) { Icon(Icons.Outlined.Close, tr(Str.ClearAction), Modifier.size(20.dp), tint = FluxPalette.textSecondary) }
        }
        if (searchFocused || query.isNotEmpty()) TextButton({ cancelSearch() }) { Text(tr(Str.Cancel), fontSize = 15.sp) }
        }
        if (state.networkPaused) {
            // 作者: long
            // 网络策略暂停会保留任务断点；这里说明等待 Wi-Fi 的原因，避免被误判为下载卡住。
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(FluxPalette.warningSurface)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Outlined.WifiOff, contentDescription = null, tint = FluxPalette.warningAlt, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    tr(Str.NetworkPaused),
                    fontSize = 11.5.sp,
                    color = FluxPalette.warning,
                    modifier = Modifier.weight(1f),
                )
            }
        }
        QueueFilterStrip(
            selected = selectedFilter,
            counts = mapOf(
                AndroidQueueFilter.All to state.tasks.size,
                AndroidQueueFilter.Unfinished to state.tasks.count { it.state in setOf("running", "queued", "paused") },
                AndroidQueueFilter.Ended to finishedCount,
                AndroidQueueFilter.Failed to state.tasks.count { it.state == "failed" },
            ),
            onSelected = { model.setQueueFilter(it.key) },
        )
        if (state.isLoading && state.tasks.isEmpty()) {
            Column(Modifier.padding(horizontal = 16.dp).clip(ContinuousShape(24.dp)).background(FluxPalette.surfaceCard)) {
                repeat(3) { TaskSkeleton() }
            }
        } else if (visibleTasks.isEmpty()) {
            EmptyQueue(filtered = state.tasks.isNotEmpty(), query = query, onClear = { cancelSearch() })
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = listState,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 16.dp, end = 16.dp, bottom = bottomContentPadding),
                // 作者: long
                // 下载列表按任务卡连续排列，避免卡片间的外边距打断状态色和进度背景的连续阅读。
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                itemsIndexed(visibleTasks, key = { _, task -> task.id }) { index, task ->
                    Box(Modifier.clip(ContinuousShape(24.dp, roundTop = index == 0, roundBottom = index == visibleTasks.lastIndex))) {
                        TaskRow(task, model, onTaskOrigin)
                    }
                }
            }
        }
    }
    if (confirmClearFinished) {
        AlertDialog(
            onDismissRequest = { confirmClearFinished = false },
            title = { Text(tr(Str.ClearFinishedTitle), fontSize = 16.sp) },
            text = { Text(tr(Str.ClearFinishedMessage, finishedCount), fontSize = 13.sp) },
            confirmButton = {
                TextButton(onClick = { confirmClearFinished = false; model.clearFinishedTasks() }) { Text(tr(Str.ClearAction)) }
            },
            dismissButton = { TextButton(onClick = { confirmClearFinished = false }) { Text(tr(Str.Cancel)) } },
        )
    }
}

@Composable
internal fun QueueFilterStrip(
    selected: AndroidQueueFilter,
    counts: Map<AndroidQueueFilter, Int>,
    onSelected: (AndroidQueueFilter) -> Unit,
) {
    val labels = mapOf(
        AndroidQueueFilter.All to tr(Str.FilterAll),
        AndroidQueueFilter.Unfinished to tr(Str.FilterUnfinished),
        AndroidQueueFilter.Ended to tr(Str.FilterEnded),
        AndroidQueueFilter.Failed to tr(Str.FilterFailed),
    )
    BoxWithConstraints(Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 16.dp).fillMaxWidth()
        .height(48.dp).background(FluxPalette.surfaceMuted, CircleShape).padding(4.dp)) {
        val slot = maxWidth / 4
        val position by animateDpAsState(slot * selected.ordinal, spring(0.86f, 460f), label = "queue-filter")
        Box(Modifier.offset(x = position).width(slot).height(40.dp).background(FluxPalette.surfaceCard, CircleShape))
        Row {
        AndroidQueueFilter.values().forEach { filter ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
                    .semantics { this.selected = filter == selected }
                    .fluxPress({ onSelected(filter) }, role = Role.Tab),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    "${labels.getValue(filter)}(${counts[filter] ?: 0})",
                    color = if (filter == selected) FluxPalette.accentStrong else FluxPalette.textMuted,
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        }
    }
}

@Composable
internal fun EmptyQueue(filtered: Boolean = false, query: String = "", onClear: () -> Unit = {}) {
    Column(
        modifier = Modifier.fillMaxSize().padding(start = 16.dp, end = 16.dp, bottom = 88.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                Modifier.fillMaxWidth().padding(vertical = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(Modifier.size(96.dp).clip(ContinuousShape(28.dp)).background(FluxPalette.surfaceCard), contentAlignment = Alignment.Center) {
                    Icon(if (query.isNotBlank()) Icons.Outlined.Search else Icons.Outlined.Download, contentDescription = null, tint = FluxPalette.accent, modifier = Modifier.size(36.dp))
                }
                Spacer(Modifier.height(10.dp))
                Text(if (query.isNotBlank()) tr(Str.SearchNoResults) else tr(if (filtered) Str.EmptyFilteredQueue else Str.EmptyQueueTitle), color = FluxPalette.textPrimary, fontSize = 17.sp)
                if (query.isNotBlank()) {
                    Text(query, Modifier.padding(horizontal = 24.dp, vertical = 8.dp), color = FluxPalette.textSecondary, fontSize = 13.sp, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    TextButton(onClear) { Text(tr(Str.ClearSearch), fontSize = 15.sp) }
                } else if (!filtered) Text(tr(Str.EmptyQueueHint), color = FluxPalette.textSecondary, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun TaskSkeleton() {
    Row(Modifier.fillMaxWidth().height(104.dp).padding(16.dp)) {
        FluxSkeleton(Modifier.size(38.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            FluxSkeleton(Modifier.fillMaxWidth(0.85f).height(16.dp))
            FluxSkeleton(Modifier.fillMaxWidth(0.6f).height(12.dp))
            FluxSkeleton(Modifier.fillMaxWidth(0.74f).height(10.dp))
        }
    }
}
