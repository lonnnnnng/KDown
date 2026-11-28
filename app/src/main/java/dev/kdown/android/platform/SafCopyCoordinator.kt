package dev.kdown.android.platform

import dev.kdown.android.data.QueueTask
import java.util.concurrent.ConcurrentHashMap
import dev.kdown.android.ui.i18n.Str
import dev.kdown.android.ui.i18n.trApp

/**
 * 作者: long
 * 队列状态仍由 Rust 决定；这里仅在完成态触发一次 SAF 文件复制，
 * 不把"已下载到私有目录"冒充"已保存到用户目录"。
 */
internal class SafCopyCoordinator(
    private val settingsStore: AndroidSettingsStore,
    private val safStorage: SafStorage,
) {
    private val inFlight = ConcurrentHashMap.newKeySet<String>()

    fun isTreeUri(path: String): Boolean = safStorage.isTreeUri(path)

    fun newTaskId(outputPath: String): String? = safStorage.newTaskId(outputPath)

    fun stagingPath(taskId: String): String = safStorage.stagingPath(taskId)

    fun rememberTarget(taskId: String, target: String) = settingsStore.rememberSafTarget(taskId, target)

    fun markPending(taskId: String) = settingsStore.markSafPending(taskId)

    fun forget(taskId: String) {
        settingsStore.forgetSafTarget(taskId)
        safStorage.forget(taskId)
    }

    /** 作者: long；由前台服务等待复制完成后再通知，不再依赖页面协程存活。 */
    fun copyCompleted(task: QueueTask): Result<Unit> = runCatching {
        val target = settingsStore.safTarget(task.id) ?: return@runCatching
        if (settingsStore.isSafCopied(task.id) || !inFlight.add(task.id)) return@runCatching
        try {
            val files = safStorage.copy(task, target)
            // 删除任务可能和复制并发，不能用迟到的复制结果重新创建已删除的目标配置。
            if (settingsStore.safTarget(task.id) == target) settingsStore.markSafCopied(task.id, files)
        } finally {
            inFlight.remove(task.id)
        }
    }
}
