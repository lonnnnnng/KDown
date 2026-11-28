package dev.kdown.android.platform

import androidx.test.ext.junit.runners.AndroidJUnit4
import dev.kdown.android.BuildConfig
import dev.kdown.android.data.KOTLIN_APP_VERSION
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** 作者: long；正式包只更新到 KDown 的正式 arm64 资产，草稿、预发布和错误来源不能混入。 */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class AndroidUpdateCheckerTest {
    @Test fun displayedVersionComesFromApk() = assertEquals(BuildConfig.VERSION_NAME, KOTLIN_APP_VERSION)

    @Test fun comparesAlphaNumbersAndStableVersions() {
        assertTrue(compareVersions("v1.0.0-alpha.10", "1.0.0-alpha.9") > 0)
        assertTrue(compareVersions("1.0.0-alpha.9", "1.0.0-alpha.10") < 0)
        assertTrue(compareVersions("1.0.0", "1.0.0-alpha.99") > 0)
        assertEquals(0, compareVersions("v1.0.0+123", "1.0.0"))
    }

    @Test fun ignoresPrereleasesDraftsAndWrongArchitectures() {
        val releases = JSONArray()
            .put(release("1.3.0").put("prerelease", true))
            .put(release("1.1.0"))
            .put(release("1.2.0").put("draft", true))
            .put(release("1.2.0", "x86_64"))
            .put(release("1.2.0-alpha.1"))
            .put(release("1.0.0"))
        val report = AndroidUpdateChecker.parseReleases(releases, "1.0.0")
        assertEquals("1.1.0", report.latestVersion)
        assertTrue(report.hasUpdate)
        assertTrue(report.downloadUrl!!.contains("arm64-v8a"))
        assertEquals("release notes", report.releaseNotes)
    }

    @Test fun currentOrNewerLocalBuildDoesNotSuggestDowngrade() {
        val releases = JSONArray().put(release("1.0.0"))
        assertFalse(AndroidUpdateChecker.parseReleases(releases, "1.0.0").hasUpdate)
        assertFalse(AndroidUpdateChecker.parseReleases(releases, "1.1.0").hasUpdate)
    }

    @Test fun rejectsForeignAssetsAndMissingApk() {
        val wrong = release("1.2.0")
        wrong.getJSONArray("assets").getJSONObject(0).put("browser_download_url", "https://example.com/update.apk")
        val missing = release("1.3.0").put("assets", JSONArray())
        assertEquals("1.0.0", AndroidUpdateChecker.parseReleases(JSONArray().put(wrong).put(missing).put(release("1.0.0")), "1.0.0").latestVersion)
    }

    private fun release(version: String, abi: String = "arm64-v8a") = JSONObject()
        .put("tag_name", "v$version").put("html_url", "https://github.com/lonnnnnng/KDown/releases/tag/v$version")
        .put("body", "release notes").put("assets", JSONArray().put(JSONObject()
            .put("name", "KDown-$version-android-$abi.apk")
            .put("browser_download_url", "https://github.com/lonnnnnng/KDown/releases/download/v$version/KDown-$version-android-$abi.apk")))
}
