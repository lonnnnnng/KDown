package dev.kdown.android

import android.media.MediaExtractor
import android.media.MediaMuxer
import android.media.MediaCodec
import java.io.File
import java.nio.ByteBuffer
import dev.kdown.android.ui.i18n.Str
import dev.kdown.android.ui.i18n.trApp

/**
 * Android 原生 TS -> MP4 轻量转封装器。
 *
 * 作者: long
 * Rust 负责下载和分片合并；Android 端只在传统 HLS 已完成、用户没有选择保留 TS 时，
 * 使用系统媒体栈复制音视频轨道。这样不引入 ffmpeg，也不会把转换失败误报成 MP4。
 */
internal object AndroidHlsRemuxer {
    private const val BUFFER_SIZE = 1024 * 1024

    fun remuxTransportStream(source: File, target: File, selectedAudio: File? = null): Result<Long> = runCatching {
        require(source.isFile && source.length() > 0L) { trApp(Str.RemuxNoTs) }
        require(selectedAudio == null || selectedAudio.isFile && selectedAudio.length() > 0L) { trApp(Str.RemuxNoTrack) }
        target.parentFile?.mkdirs()
        val temporary = File(target.parentFile, "${target.name}.mux.part")
        if (temporary.exists() && !temporary.delete()) error(trApp(Str.RemuxCannotOverwrite))
        val extractors = mutableListOf<MediaExtractor>()
        var muxer: MediaMuxer? = null
        var started = false
        try {
            val muxerInstance = MediaMuxer(
                temporary.absolutePath,
                MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4,
            )
            muxer = muxerInstance
            val tracks = mutableListOf<Triple<MediaExtractor, Int, Int>>()
            listOfNotNull(source, selectedAudio).forEachIndexed { sourceIndex, input ->
                val extractor = MediaExtractor().also { extractors.add(it) }
                extractor.setDataSource(input.absolutePath)
                var externalAudioAdded = false
                for (index in 0 until extractor.trackCount) {
                    val format = extractor.getTrackFormat(index)
                    val mime = format.getString(android.media.MediaFormat.KEY_MIME).orEmpty()
                    // 作者: long
                    // 显式音轨替换视频中的旧音频，不能把原声和用户选择的音轨一起塞入结果。
                    val include = if (sourceIndex == 0) {
                        mime.startsWith("video/") || selectedAudio == null && mime.startsWith("audio/")
                    } else mime.startsWith("audio/") && !externalAudioAdded
                    if (include) {
                        tracks.add(Triple(extractor, index, muxerInstance.addTrack(format)))
                        if (sourceIndex > 0) externalAudioAdded = true
                    }
                }
                if (sourceIndex > 0) require(externalAudioAdded) { trApp(Str.RemuxNoTrack) }
            }
            require(tracks.isNotEmpty()) { trApp(Str.RemuxNoTrack) }
            val origins = extractors.associateWith { extractor ->
                tracks.filter { it.first === extractor }.map { (_, index, _) ->
                    extractor.selectTrack(index)
                    extractor.seekTo(0L, MediaExtractor.SEEK_TO_CLOSEST_SYNC)
                    val first = extractor.sampleTime.coerceAtLeast(0L)
                    extractor.unselectTrack(index)
                    first
                }.minOrNull() ?: 0L
            }
            muxerInstance.start()
            started = true
            var buffer = ByteBuffer.allocateDirect(BUFFER_SIZE)
            val bufferInfo = MediaCodec.BufferInfo()
            tracks.forEach { (extractor, sourceTrack, outputTrack) ->
                // 作者: long
                // MediaExtractor 的游标会随着上一条轨道读到 EOF；切换音视频轨道前必须重新定位，
                // 否则双轨 TS 可能只写入第一条轨道，生成的 MP4 会缺音频或缺视频。
                extractor.selectTrack(sourceTrack)
                extractor.seekTo(0L, MediaExtractor.SEEK_TO_CLOSEST_SYNC)
                while (true) {
                    // 作者: long；部分系统读取大样本时直接抛异常，先按样本长度扩容才能兼容高码率视频。
                    if (android.os.Build.VERSION.SDK_INT >= 28) {
                        val required = extractor.sampleSize
                        require(required <= 32L * 1024 * 1024) { trApp(Str.RemuxNoTrack) }
                        if (required > buffer.capacity()) buffer = ByteBuffer.allocateDirect(required.toInt())
                    }
                    buffer.clear()
                    var sampleSize = extractor.readSampleData(buffer, 0)
                    if (sampleSize < 0) break
                    if (sampleSize > buffer.capacity()) {
                        require(sampleSize <= 32 * 1024 * 1024) { trApp(Str.RemuxNoTrack) }
                        buffer = ByteBuffer.allocateDirect(sampleSize)
                        sampleSize = extractor.readSampleData(buffer, 0)
                    }
                    bufferInfo.offset = 0
                    bufferInfo.size = sampleSize
                    bufferInfo.presentationTimeUs = (extractor.sampleTime - origins.getValue(extractor)).coerceAtLeast(0L)
                    bufferInfo.flags = extractor.sampleFlags
                    muxerInstance.writeSampleData(outputTrack, buffer, bufferInfo)
                    extractor.advance()
                }
                extractor.unselectTrack(sourceTrack)
            }
            muxerInstance.stop()
            started = false
            muxerInstance.release()
            muxer = null
            require(temporary.isFile && temporary.length() > 0L) { trApp(Str.RemuxEmpty) }
            // 作者: long
            // 同目录原子替换兼容 fMP4 原地合流；任何失败都保留原视频、音轨和旧的有效产物。
            check(temporary.renameTo(target)) { trApp(Str.RemuxCannotOverwrite) }
            target.length()
        } finally {
            if (started) runCatching { muxer?.stop() }
            runCatching { muxer?.release() }
            extractors.forEach { runCatching { it.release() } }
            temporary.delete()
        }
    }
}
