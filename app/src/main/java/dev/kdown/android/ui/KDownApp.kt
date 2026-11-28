package dev.kdown.android.ui
import dev.kdown.android.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.queue.*
import dev.kdown.android.ui.settings.*
import dev.kdown.android.ui.newtask.*

import android.Manifest
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.semantics.Role
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Download as DownloadOutlined
import androidx.compose.material.icons.outlined.Settings as SettingsOutlined
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.kdown.android.data.*
import dev.kdown.android.ui.collectAsStateCompat
import dev.kdown.android.viewmodel.HomeTab
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import dev.kdown.android.viewmodel.*
import dev.kdown.android.ui.i18n.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun KDownApp(model: NativeViewModel) {
    val state by model.state.collectAsStateCompat()
    val context = LocalContext.current
    var showNewTask by rememberSaveable { mutableStateOf(false) }
    var showExitConfirm by rememberSaveable { mutableStateOf(false) }
    var newTaskOrigin by remember { mutableStateOf<Rect?>(null) }
    var taskOrigin by remember { mutableStateOf<Rect?>(null) }
    val pageState = rememberSaveableStateHolder()
    // S5：从剪贴板提示条进入新建任务时，把链接带进弹框。
    var pendingClipboardSource by rememberSaveable { mutableStateOf<String?>(null) }
    // 作者: long
    // 一级页面返回只退出当前 Activity；Rust 队列和前台服务继续负责已入队任务，避免用户误触返回键时中断下载。
    BackHandler {
        showExitConfirm = true
    }
    val notificationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        model.clearNotificationPermissionRequest()
        // 作者: long
        // Android 首次授权通知后，之前被系统暂缓的前台服务不会自动重试；刷新会重新检查队列并唤起 runner。
        model.refresh()
    }
    val outputDirectoryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        uri?.let(model::selectOutputDirectory)
    }
    val knownHostsLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let(model::importSftpKnownHosts)
    }

    androidx.compose.runtime.LaunchedEffect(state.notificationPermissionRequest) {
        if (state.notificationPermissionRequest && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    androidx.compose.runtime.LaunchedEffect(state.selectedTab) {
        // 作者: long
        // Rust 下载在前台服务中执行，Activity 不应持有执行协程；这里只轮询持久化快照，
        // 让任务卡片在切回前台后持续显示真实进度、速度和完成时间。
        while (isActive) {
            if (state.selectedTab == HomeTab.Tasks) model.refreshSnapshot()
            delay(1_000)
        }
    }

    val dockHeight = with(LocalDensity.current) { (28.dp + 2.dp + 14.5.sp.toDp() + 8.dp).coerceAtLeast(62.dp) }
    val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding().coerceAtLeast(21.dp)
    // 作者: long；按悬浮操作区真实高度留出滚动尾部，三键导航和大字体不会挡住最后一个任务或设置项。
    val bottomContentPadding = dockHeight + bottomInset + 16.dp
    Box(Modifier.fillMaxSize().background(FluxPalette.background).windowInsetsPadding(WindowInsets.statusBars)) {
        Column(Modifier.fillMaxSize()) {
            state.clipboardSuggestion?.let { source ->
                ClipboardSuggestionBar(
                    source = source,
                    onCreate = {
                        pendingClipboardSource = model.consumeClipboardSuggestion()
                        model.clearNewTaskError()
                        showNewTask = true
                    },
                    onDismiss = model::dismissClipboardSuggestion,
                )
            }
            state.notice?.let { notice ->
                Text(
                    text = notice,
                    modifier = Modifier.fillMaxWidth().background(FluxPalette.surfaceTintAlt2).padding(horizontal = 16.dp, vertical = 8.dp),
                    color = FluxPalette.accentDarker,
                    fontSize = 12.sp,
                )
            }
            AnimatedContent(state.selectedTab, modifier = Modifier.weight(1f), transitionSpec = {
                val direction = if (targetState == HomeTab.Settings) 1 else -1
                (fadeIn(tween(180)) + slideInHorizontally(tween(260, easing = FastOutSlowInEasing)) { direction * it / 12 })
                    .togetherWith(fadeOut(tween(120)) + slideOutHorizontally(tween(240)) { -direction * it / 12 })
            }, label = "home-page") { page -> pageState.SaveableStateProvider(page.name) { when (page) {
                HomeTab.Tasks -> QueueScreen(state, model, onTaskOrigin = { taskOrigin = it }, bottomContentPadding = bottomContentPadding)
                HomeTab.Settings -> SettingsScreen(
                    state,
                    model,
                    onChooseOutputDirectory = { outputDirectoryLauncher.launch(null) },
                    onChooseKnownHosts = { knownHostsLauncher.launch(arrayOf("text/*", "application/octet-stream")) },
                    bottomContentPadding = bottomContentPadding,
                )
            } } }
        }
        Row(Modifier.align(Alignment.BottomCenter).padding(start = 21.dp, end = 21.dp, bottom = bottomInset),
            horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            BoxWithConstraints(Modifier.width(188.dp).height(dockHeight).shadow(8.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.06f), spotColor = Color.Black.copy(alpha = 0.1f))
                .background(FluxPalette.floating, CircleShape).padding(4.dp)) {
                val slot = maxWidth / 2
                val offset by animateDpAsState(if (state.selectedTab == HomeTab.Tasks) 0.dp else slot,
                    spring(0.82f, 430f), label = "dock-selection")
                Box(Modifier.offset(x = offset).width(slot).height(dockHeight - 8.dp).background(FluxPalette.surfaceTint, CircleShape))
                Row {
                    BottomNavItem(state.selectedTab == HomeTab.Tasks, Icons.Outlined.DownloadOutlined, tr(Str.TabTasks), { model.selectTab(HomeTab.Tasks) }, Modifier.weight(1f).height(dockHeight - 8.dp))
                    BottomNavItem(state.selectedTab == HomeTab.Settings, Icons.Outlined.SettingsOutlined, tr(Str.TabSettings), { model.selectTab(HomeTab.Settings) }, Modifier.weight(1f).height(dockHeight - 8.dp))
                }
            }
            // 作者: long；新建是全局操作，保留独立按钮让两页 Dock 的位置与触控区域始终一致。
            run {
                Box(Modifier.size(dockHeight).onGloballyPositioned { newTaskOrigin = it.boundsInWindow() }
                    .shadow(6.dp, CircleShape, ambientColor = Color.Black.copy(alpha = 0.06f), spotColor = Color.Black.copy(alpha = 0.1f))
                    .background(MaterialTheme.colorScheme.primary, CircleShape)
                    .fluxPress({ model.clearNewTaskError(); showNewTask = true }), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Add, tr(Str.NewTask), Modifier.size(26.dp), tint = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
    }

    FluxModalHost(Unit.takeIf { showNewTask }, origin = newTaskOrigin, covered = state.torrentSelection != null) {
        NewTaskDialog(
            defaultOutputPath = state.settings.outputPath,
            initialSource = pendingClipboardSource,
            onDismiss = { model.cancelNewTask(); showNewTask = false; pendingClipboardSource = null },
            credentialReferences = state.credentialReferences,
            hlsVariants = state.hlsVariants,
            hlsAudioRenditions = state.hlsAudioRenditions,
            hlsVariantsSource = state.hlsVariantsSource,
            hlsVariantsLoading = state.hlsVariantsLoading,
            hlsVariantsError = state.hlsVariantsError,
            onLoadHlsVariants = model::loadHlsVariants,
            torrentMetadataLoading = state.torrentMetadataLoading,
            torrentMetadataError = state.torrentMetadataError,
            newTaskSubmitting = state.newTaskSubmitting,
            newTaskError = state.newTaskError,
            onSourceChanged = model::clearNewTaskError,
            onConfirm = { source, fileName, outputPath, credentialRef, expectedSha256, hlsVariantIndex, hlsAudioIndex, hlsKeepTransportStream ->
                model.addTask(
                    source,
                    fileName,
                    outputPath,
                    credentialRef,
                    expectedSha256,
                    hlsVariantIndex,
                    hlsAudioIndex,
                    hlsKeepTransportStream,
                    onQueued = { model.clearNewTaskError(); showNewTask = false; pendingClipboardSource = null },
                )
            },
        )
    }

    FluxModalHost((state.updateReport to state.updateError).takeIf { it.first != null || it.second != null }) { update ->
        val report = update.first
        UpdateResultDialog(
            report = report,
            error = update.second,
            onDismiss = model::clearUpdateReport,
            onDownload = report?.downloadUrl?.let { url -> { model.clearUpdateReport(); model.openExternalUrl(url) } },
            onOpenRelease = { model.clearUpdateReport(); model.openExternalUrl(report?.releaseUrl ?: "https://github.com/lonnnnnng/KDown/releases") },
        )
    }

    FluxModalHost(state.torrentSelection) { selection ->
        TorrentSelectionDialog(
            selection = selection,
            isConfirming = state.isConfirmingTorrent,
            error = state.newTaskError,
            onDismiss = model::cancelTorrentSelection,
            onConfirm = { selected -> model.confirmTorrentSelection(selection, selected) },
        )
    }

    FluxModalHost(state.torrentDetail, origin = taskOrigin) { selection ->
        val task = state.torrentDetailTask
        TorrentDetailsDialog(
            selection = selection,
            onDismiss = model::closeTorrentDetails,
            onOpenFile = task?.takeIf { it.state == "finished" }?.let { current ->
                { file -> model.openTorrentFile(current, file) }
            },
            onShareFile = task?.takeIf { it.state == "finished" }?.let { current ->
                { file -> model.shareTorrentFile(current, file) }
            },
        )
    }

    FluxModalHost(state.actionTask, origin = taskOrigin) { task ->
        TaskActionsDialog(
            task = task,
            onDismiss = model::closeTaskActions,
            onPause = { model.closeTaskActions(); model.pause(task) },
            onResume = { model.closeTaskActions(); model.resume(task) },
            onRetry = { model.closeTaskActions(); model.retry(task) },
            onOpen = { model.openTask(task) },
            onShare = { model.shareTask(task) },
            onCopySource = { model.copySource(task) },
            onDetails = {
                model.closeTaskActions()
                if (task.isTorrentResource) model.showTorrentDetails(task)
            },
            onProperties = {
                model.closeTaskActions()
                model.showTaskProperties(task)
            },
            onRemove = { model.closeTaskActions(); model.remove(task) },
        )
    }

    FluxModalHost(state.propertiesTask, origin = taskOrigin) { task ->
        TaskPropertiesDialog(task = task, onDismiss = model::closeTaskProperties)
    }

    if (showExitConfirm) {
        AlertDialog(
            onDismissRequest = { showExitConfirm = false },
            title = { Text(tr(Str.QuitKDown), fontSize = 16.sp) },
            text = { Text(tr(Str.QuitMessage), fontSize = 13.sp) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showExitConfirm = false
                        (context as? ComponentActivity)?.finish()
                    },
                ) { Text(tr(Str.Quit)) }
            },
            dismissButton = {
                TextButton(onClick = { showExitConfirm = false }) { Text(tr(Str.Cancel)) }
            },
        )
    }
}

/**
 * 作者: long
 * S5 剪贴板提示条。用内联横条而不是弹框：用户可能在刚启动就想手动新建任务，
 * 弹框会抢焦点；横条只占一行，点“新建”才把链接带进新建弹框。
 */
@Composable
internal fun ClipboardSuggestionBar(
    source: String,
    onCreate: () -> Unit,
    onDismiss: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(FluxPalette.successSurface)
            .padding(start = 16.dp, end = 4.dp, top = 4.dp, bottom = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            Icons.Default.ContentPaste,
            contentDescription = null,
            tint = FluxPalette.successAlt,
            modifier = Modifier.size(15.dp),
        )
        Spacer(Modifier.width(6.dp))
        Column(Modifier.weight(1f)) {
            Text(tr(Str.ClipboardDetected), color = FluxPalette.successAlt, fontSize = 11.sp, maxLines = 1)
            Text(
                source,
                color = FluxPalette.successText,
                fontSize = 10.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        TextButton(onClick = onCreate) { Text(tr(Str.Create), fontSize = 12.sp) }
        TextButton(onClick = onDismiss) { Text(tr(Str.Ignore), fontSize = 12.sp, color = FluxPalette.successTextAlt) }
    }
}

@Composable
internal fun BottomNavItem(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val contentColor = if (selected) FluxPalette.accentStrong else FluxPalette.textPrimary
    Box(
        modifier = modifier
            .semantics { this.selected = selected }
            .fluxPress(onClick, role = Role.Tab),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            // 作者: long
            // 图标与文字作为整体在安全容器内居中，避免固定偏移再次把文字推出父布局。
            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp, Alignment.CenterVertically),
            ) {
                Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(28.dp))
                Text(
                    label,
                    color = contentColor,
                    fontSize = 10.sp,
                    lineHeight = 14.5.sp,
                    fontWeight = FontWeight.Normal,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
