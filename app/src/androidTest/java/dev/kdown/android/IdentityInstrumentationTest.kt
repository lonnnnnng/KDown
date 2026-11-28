package dev.kdown.android

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import dev.kdown.android.core.RustCoreBridge
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

/** 作者: long；更换应用身份后必须实际加载 JNI，符号存在并不能证明 R8 后的调用链可用。 */
@RunWith(AndroidJUnit4::class)
class IdentityInstrumentationTest {
    @Test fun independentIdentityLoadsRustAndDetectsAllProtocols() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        assertTrue(context.packageName in setOf("dev.kdown.android", "dev.kdown.android.releaseTest"))
        assertEquals("KDown", context.applicationInfo.loadLabel(context.packageManager).toString())
        assertTrue(RustCoreBridge.loadError, RustCoreBridge.isLoaded)
        assertEquals(context.packageManager.getPackageInfo(context.packageName, 0).versionName, RustCoreBridge.version())
        assertEquals("1", RustCoreBridge.abi())
        val cases = listOf(
            "http://example.com/a" to "http", "https://example.com/a" to "https",
            "webdav://example.com/a" to "webdav", "webdavs://example.com/a" to "webdavs",
            "ftp://example.com/a" to "ftp", "ftps://example.com/a" to "ftps",
            "sftp://example.com/a" to "sftp", "smb://example.com/a" to "smb",
            "https://example.com/a.m3u8" to "m3u8", "https://example.com/a.torrent" to "torrent",
            "magnet:?xt=urn:btih:0123456789012345678901234567890123456789" to "magnet",
            "ed2k://|file|a.txt|10|01234567890123456789012345678901|/" to "ed2k",
        )
        cases.forEach { (source, protocol) ->
            val response = JSONObject(RustCoreBridge.detect(source))
            assertTrue(response.toString(), response.getBoolean("ok"))
            assertEquals(protocol, response.getJSONObject("data").getString("protocol"))
        }
    }
}
