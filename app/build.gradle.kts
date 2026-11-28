import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// 作者: long
// 正式包使用 KDown 独立签名；本地配置和 CI 环境变量都不进入源码或构建日志。
val signingProperties = Properties()
val signingPropertiesFile = file(System.getenv("KDOWN_SIGNING_PROPERTIES") ?: rootProject.file("key.properties").absolutePath)
if (signingPropertiesFile.isFile) {
    signingPropertiesFile.inputStream().use { signingProperties.load(it) }
}
mapOf("storeFile" to "KDOWN_KEYSTORE_FILE", "storePassword" to "KDOWN_STORE_PASSWORD",
    "keyAlias" to "KDOWN_KEY_ALIAS", "keyPassword" to "KDOWN_KEY_PASSWORD").forEach { (key, variable) ->
    System.getenv(variable)?.takeIf { it.isNotBlank() }?.let { signingProperties.setProperty(key, it) }
}
val hasReleaseKeystore = listOf(
    "storeFile",
    "storePassword",
    "keyAlias",
    "keyPassword",
).all { signingProperties[it]?.toString()?.isNotBlank() == true }

android {
    namespace = "dev.kdown.android"
    compileSdk = 36

    // 作者: long
    // 日常回归继续使用 Debug 变体；只有 Release 验收显式打开开关时，才生成
    // releaseTest instrumentation，避免普通 connectedDebugAndroidTest 被混淆产物拖慢。
    testBuildType = if (project.findProperty("kdownReleaseInstrumentation") == "true") {
        "releaseTest"
    } else {
        "debug"
    }

    defaultConfig {
        applicationId = "dev.kdown.android"
        minSdk = 24
        targetSdk = 36
        versionCode = 2
        versionName = "1.0.1"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        testProguardFiles("test-proguard-rules.pro")

        ndk {
            // 作者: long
            // 正式安装包仅提供 arm64，避免把未验收的架构和重复 native 库带入发行包。
            abiFilters += "arm64-v8a"
        }
    }

    signingConfigs {
        create("release") {
            if (hasReleaseKeystore) {
                keyAlias = signingProperties["keyAlias"] as String
                keyPassword = signingProperties["keyPassword"] as String
                storeFile = file(signingProperties["storeFile"] as String)
                storePassword = signingProperties["storePassword"] as String
            }
        }
    }

    buildTypes {
        release {
            // 作者: long；正式包同时优化代码和资源，JNI 入口由最小 keep 规则保留，不能为减包破坏 Rust 调用。
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfig = signingConfigs.getByName("release")
        }

        // 作者: long
        // releaseTest 复用正式 Release 的 R8/资源收缩规则，使用独立包名和测试保留规则，
        // 这样可以在不覆盖用户安装的 Release APK 的情况下运行 connected instrumentation，
        // 直接验证混淆后的 JNI、队列和协议入口，而不是把 Debug 测试 APK 强行套到 Release 包上。
        create("releaseTest") {
            initWith(getByName("release"))
            applicationIdSuffix = ".releaseTest"
            isDebuggable = false
            signingConfig = signingConfigs.getByName("debug")
            proguardFile("release-test-proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
        // 作者: long
        // Rust 侧日志级别按构建类型区分，需要 BuildConfig.DEBUG。
        buildConfig = true
    }

    packaging {
        jniLibs {
            useLegacyPackaging = false
        }
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    testOptions {
        unitTests {
            // Robolectric 需要真实资源与清单才能 inflate Compose 主题。
            isIncludeAndroidResources = true
        }
    }
}

// 作者: long；任何正式 Release 打包入口都必须有独立签名，禁止悄悄用 debug 证书发版。
val requireReleaseSigning by tasks.registering {
    doLast { check(hasReleaseKeystore) { "KDown Release 需要有效签名配置，请设置 KDOWN_SIGNING_PROPERTIES 或 key.properties" } }
}
tasks.matching { it.name == "preReleaseBuild" }.configureEach { dependsOn(requireReleaseSigning) }

// 作者: long；用实际 Release 依赖解析结果生成说明，不能把旧 Flutter 的依赖清单当作 Kotlin 包的清单。
tasks.register("exportDependencyInventory") {
    doLast {
        val modules = configurations.getByName("releaseRuntimeClasspath").incoming.resolutionResult.allComponents
            .mapNotNull { it.id as? org.gradle.api.artifacts.component.ModuleComponentIdentifier }
            .map { mapOf("group" to it.group, "name" to it.module, "version" to it.version) }
            .sortedBy { it.getValue("group") + ":" + it.getValue("name") }
        val target = layout.buildDirectory.file("dependency-inventory.json").get().asFile
        target.parentFile.mkdirs()
        target.writeText(groovy.json.JsonOutput.prettyPrint(groovy.json.JsonOutput.toJson(modules)))
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.documentfile:documentfile:1.0.1")
    implementation("androidx.camera:camera-camera2:1.5.3")
    implementation("androidx.camera:camera-lifecycle:1.5.3")
    implementation("androidx.camera:camera-view:1.5.3")
    implementation("com.google.mlkit:barcode-scanning:17.3.0")
    implementation("androidx.compose.ui:ui:1.7.5")
    implementation("androidx.compose.ui:ui-tooling-preview:1.7.5")
    implementation("androidx.compose.foundation:foundation:1.7.5")
    implementation("androidx.compose.material3:material3:1.3.1")
    implementation("androidx.compose.material:material-icons-extended:1.7.5")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    // 作者: long
    // releaseTest 会对测试 APK 也执行 R8；AndroidX Test 的 tracing 代码把这两个
    // 可选类型作为签名引用，显式放进测试 classpath，避免 Release 验收在打包阶段失败。
    androidTestImplementation("androidx.concurrent:concurrent-futures:1.1.0")
    androidTestImplementation("com.google.errorprone:error_prone_annotations:2.36.0")
    androidTestImplementation("androidx.tracing:tracing:1.2.0")
    androidTestImplementation("com.google.zxing:core:3.4.1")
    // 作者: long
    // 属性面板这类纯展示组件用 Robolectric + Compose 测试锁定字段。
    // 不走 androidTest 是因为 Espresso 在 API 31+ 会反射调用已被移除的
    // InputManager.getInstance()，导致所有 Compose instrumentation 测试在 onIdle 阶段崩溃。
    testImplementation("org.robolectric:robolectric:4.14.1")
    testImplementation("androidx.test.ext:junit:1.3.0")
    testImplementation("androidx.compose.ui:ui-test-junit4:1.7.5")
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.7.5")
    debugImplementation("androidx.compose.ui:ui-tooling:1.7.5")
}
