package dev.kdown.android.platform

import dev.kdown.android.AndroidHlsRemuxer
import dev.kdown.android.data.QueueTask
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.concurrent.ConcurrentHashMap

/**
 * 作者: long
 * Android arm64 包不携带 ffmpeg，传统 HLS 由 Rust 保留为 TS 后在这里尝试系统级转封装；
 * 只有实际生成非空 MP4 后才把 TS 删除，失败路径继续保留可播放的原始 TS。
 */
internal class HlsRemuxCoordinator {
    private val inFlight = ConcurrentHashMap.newKeySet<String>()

    /** 作者: long；服务串行等待合流完成，成功产物才能进入 SAF 导出和完成通知。 */
    suspend fun process(task: QueueTask): Result<QueueTask> = runCatching {
        if (task.hlsKeepTransportStream || !task.source.substringBefore('?').endsWith(".m3u8", true)) return@runCatching task
        if (!inFlight.add(task.id)) return@runCatching task
        try {
            val source = File(task.outputDir, task.name)
            val audio = task.hlsAudioPath?.let(::File)
            val target = File(source.parentFile, source.nameWithoutExtension + ".mp4")
            if (!source.isFile && target.isFile && target.length() > 0L &&
                target.lastModified() >= (task.startedAtMs ?: 0L)) {
                return@runCatching task.copy(name = target.name, hlsRemuxedToMp4 = true)
            }
            if (!source.name.endsWith(".ts", true) && audio == null) return@runCatching task
            val result = withContext(Dispatchers.IO) {
                AndroidHlsRemuxer.remuxTransportStream(source, target, audio)
            }
            result.getOrThrow()
            if (source.absolutePath != target.absolutePath) source.delete()
            task.copy(name = target.name, hlsRemuxedToMp4 = true)
        } finally {
            inFlight.remove(task.id)
        }
    }
}
