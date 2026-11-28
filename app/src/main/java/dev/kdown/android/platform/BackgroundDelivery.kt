package dev.kdown.android.platform

import android.content.Context
import dev.kdown.android.data.QueueRepository
import dev.kdown.android.data.QueueTask
import java.io.File
import kotlinx.coroutines.CancellationException

/** 作者: long；下载、媒体合流和 SAF 交付属于一次任务，页面只读取交付结果。 */
internal class BackgroundDelivery(context: Context, private val queue: QueueRepository) {
    private val prefs = context.getSharedPreferences("kdown.kotlin.delivery", Context.MODE_PRIVATE)
    private val remux = HlsRemuxCoordinator()
    private val copies = SafCopyCoordinator(AndroidSettingsStore(context), SafStorage(context, File(context.filesDir, "kdown/saf-staging")))

    fun signature(task: QueueTask): String = "${task.startedAtMs}:${task.finishedAtMs}:${task.downloadedBytes}:${task.name}"

    data class Batch(val completed: Int = 0, val error: String? = null)

    fun hasPending(tasks: List<QueueTask>): Boolean = tasks.any {
        it.state == "finished" && prefs.getString("generation:${it.id}", null) != signature(it)
    }

    fun retry(task: QueueTask) {
        prefs.edit().remove("generation:${task.id}").remove("error:${task.id}").commit()
    }

    suspend fun process(): Batch {
        var failure: String? = null
        var completed = 0
        for (task in queue.snapshot().filter { it.state == "finished" }) {
            val generation = signature(task)
            // 作者: long；历史失败留在对应卡片中，不能污染下一批下载的完成通知。
            if (prefs.getString("generation:${task.id}", null) == generation) continue
            val result = runCatching {
                val media = remux.process(task).getOrThrow()
                copies.copyCompleted(media).getOrThrow()
                media.name
            }
            result.exceptionOrNull()?.let { if (it is CancellationException) throw it }
            // 作者: long；删除或重新下载后，旧收尾不能覆盖新任务的交付记录。
            if (queue.snapshot().firstOrNull { it.id == task.id }?.let(::signature) != generation) continue
            val error = result.exceptionOrNull()?.let { it.message ?: it.javaClass.simpleName }
            prefs.edit().putString("generation:${task.id}", generation)
                .putString("name:${task.id}", result.getOrNull())
                .putString("error:${task.id}", error)
                .putLong("finished:${task.id}", System.currentTimeMillis()).commit()
            failure = failure ?: error
            if (result.isSuccess) completed++
        }
        return Batch(completed, failure)
    }

    fun project(tasks: List<QueueTask>): List<QueueTask> = tasks.map { task ->
        if (task.state != "finished") task else {
            val current = prefs.getString("generation:${task.id}", null) == signature(task)
            val error = if (current) prefs.getString("error:${task.id}", null) else null
            val name = if (current) prefs.getString("name:${task.id}", null) else null
            when {
                error != null -> task.copy(state = "failed", error = error, errorCode = "delivery_failed")
                name != null -> task.copy(name = name, finishedAtMs = prefs.getLong("finished:${task.id}", task.finishedAtMs ?: 0L))
                else -> task.copy(state = "running", speedBytesPerSecond = 0L, finishedAtMs = null, deliveryPending = true)
            }
        }
    }
}
