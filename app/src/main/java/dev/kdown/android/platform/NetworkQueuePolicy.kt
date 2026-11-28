package dev.kdown.android.platform

import android.content.Context
import dev.kdown.android.data.QueueRepository
import dev.kdown.android.data.parseError
import dev.kdown.android.data.parseTasks

/** 作者: long；只有网络策略暂停的任务可以自动恢复，手动暂停必须保留用户意图。 */
internal class NetworkQueuePolicy(context: Context, storePath: String) {
    private val prefs = context.getSharedPreferences("kdown.kotlin.network.${storePath.hashCode()}", Context.MODE_PRIVATE)
    private val queue = QueueRepository(storePath)

    fun heldIds(): Set<String> = synchronized(lock) { prefs.getStringSet("held", emptySet())!!.toSet() }

    fun userAction(id: String, action: () -> String): String = synchronized(lock) {
        prefs.edit().putStringSet("held", heldIds() - id).commit()
        action()
    }

    fun enforce(allowed: Boolean, canResume: Boolean) = synchronized(lock) {
        val tasks = parseTasks(queue.listRaw())
        var held = heldIds().intersect(tasks.map { it.id }.toSet())
        if (!allowed) {
            for (task in tasks.filter { it.state == "running" || it.state == "queued" }) {
                // 作者: long
                // 先落盘暂停归属，再调用 native；即使进程在两步之间退出，下一轮仍能恢复归属。
                held = held + task.id
                prefs.edit().putStringSet("held", held).commit()
                if (parseError(queue.pause(task.id)) != null) held = held - task.id
            }
        } else if (canResume) {
            // 旧 runner 收尾前不重置 queued，防止 native 尚未观察到暂停就被 UI 恢复。
            for (task in tasks.filter { it.id in held }) {
                if (task.state != "paused" || parseError(queue.resume(task.id)) == null) held = held - task.id
            }
        }
        prefs.edit().putStringSet("held", held).commit()
        Unit
    }

    private companion object { val lock = Any() }
}
