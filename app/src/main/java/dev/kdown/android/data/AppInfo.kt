package dev.kdown.android.data

import dev.kdown.android.BuildConfig

// 作者: long
// 设置和更新检查必须使用 APK 自身的版本，避免发版只改 Gradle 后仍显示旧的预览版本。
internal val KOTLIN_APP_VERSION: String = BuildConfig.VERSION_NAME
