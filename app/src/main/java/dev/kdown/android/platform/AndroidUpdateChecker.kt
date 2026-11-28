package dev.kdown.android.platform

import android.content.Context
import android.content.Intent
import android.net.Uri
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import dev.kdown.android.ui.i18n.Str
import dev.kdown.android.ui.i18n.trApp

/**
 * 作者: long
 * 更新检查只读取 GitHub Releases 的公开接口，不引入额外依赖；版本比较与网络请求分离，
 * 让版本号规则可以脱离设备在 JVM 单测里覆盖。
 */
internal object AndroidUpdateChecker {
    private const val LATEST_RELEASE_URL = "https://api.github.com/repos/lonnnnnng/KDown/releases?per_page=100"
    private const val FALLBACK_RELEASE_URL = "https://github.com/lonnnnnng/KDown/releases"
    private const val TIMEOUT_MS = 15_000

    fun fetchLatest(currentVersion: String): AndroidUpdateReport {
        val connection = (URL(LATEST_RELEASE_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = TIMEOUT_MS
            readTimeout = TIMEOUT_MS
            setRequestProperty("Accept", "application/vnd.github+json")
            setRequestProperty("User-Agent", "KDown/$currentVersion")
        }
        return try {
            if (connection.responseCode !in 200..299) error(trApp(Str.UpdateServerError, connection.responseCode))
            parseReleases(JSONArray(connection.inputStream.bufferedReader().use { it.readText() }), currentVersion)
        } finally {
            connection.disconnect()
        }
    }

    fun openUrl(context: Context, url: String) {
        context.startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
        )
    }

    // 作者: long
    // 正式版本只展示非草稿、非预发布的稳定 APK；精确匹配版本和架构，避免误引导到测试或其他安装包。
    internal fun parseReleases(releases: JSONArray, currentVersion: String): AndroidUpdateReport {
        val candidates = buildList {
            for (index in 0 until releases.length()) {
                val release = releases.optJSONObject(index) ?: continue
                val version = normalizeVersion(release.optString("tag_name"))
                if (release.optBoolean("draft") || release.optBoolean("prerelease") ||
                    !version.matches(Regex("\\d+\\.\\d+\\.\\d+"))) continue
                val apk = matchingApkUrl(release.optJSONArray("assets") ?: JSONArray(), version) ?: continue
                add(Triple(version, release, apk))
            }
        }
        val candidate = candidates.maxWithOrNull { a, b -> compareVersions(a.first, b.first) }
            ?: error(trApp(Str.UpdateMissingVersion))
        val (version, release, apk) = candidate
        return AndroidUpdateReport(
            currentVersion = normalizeVersion(currentVersion), latestVersion = version,
            hasUpdate = compareVersions(version, currentVersion) > 0,
            releaseUrl = release.optString("html_url").takeIf { it.startsWith("https://") } ?: FALLBACK_RELEASE_URL,
            downloadUrl = apk, releaseNotes = release.optString("body").ifBlank { null },
        )
    }

    private fun matchingApkUrl(assets: JSONArray, version: String): String? = buildList {
        for (index in 0 until assets.length()) {
            val asset = assets.optJSONObject(index) ?: continue
            val name = asset.optString("name")
            val url = asset.optString("browser_download_url")
            val expected = "KDown-$version-android-arm64-v8a.apk"
            if (name == expected && url == "https://github.com/lonnnnnng/KDown/releases/download/v$version/$expected") add(url)
        }
    }.firstOrNull()
}

/** 作者: long；保留预发布序号，否则 Alpha 9 和 Alpha 10 会被误判成同一版本。 */
internal fun normalizeVersion(value: String): String =
    value.trim().removePrefix("v").substringBefore("+")

/** 按数字段逐位比较，缺失的段按 0 处理，因此 1.0.28 与 1.0.28.0 视为相同版本。 */
internal fun compareVersions(left: String, right: String): Int {
    val l = normalizeVersion(left)
    val r = normalizeVersion(right)
    val a = l.substringBefore('-').split('.').map { it.toLongOrNull() ?: 0L }
    val b = r.substringBefore('-').split('.').map { it.toLongOrNull() ?: 0L }
    for (index in 0 until maxOf(a.size, b.size)) {
        val diff = (a.getOrNull(index) ?: 0).compareTo(b.getOrNull(index) ?: 0)
        if (diff != 0) return diff
    }
    val lp = l.substringAfter('-', "")
    val rp = r.substringAfter('-', "")
    if (lp.isEmpty() || rp.isEmpty()) return when {
        lp == rp -> 0
        lp.isEmpty() -> 1
        else -> -1
    }
    val la = lp.split('.')
    val ra = rp.split('.')
    for (index in 0 until maxOf(la.size, ra.size)) {
        val x = la.getOrNull(index) ?: return -1
        val y = ra.getOrNull(index) ?: return 1
        val xn = x.toLongOrNull()
        val yn = y.toLongOrNull()
        val diff = when {
            xn != null && yn != null -> xn.compareTo(yn)
            xn != null -> -1
            yn != null -> 1
            else -> x.compareTo(y)
        }
        if (diff != 0) return diff
    }
    return 0
}
