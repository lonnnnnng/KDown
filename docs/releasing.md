# 构建与发布

作者：long。

## 本地构建

使用根目录 Gradle wrapper。Android SDK 36、Build Tools 36.0.0、NDK 28.2.13676358，JDK 17；Rust stable 与 cargo-ndk 4.1.2。

```sh
cargo test --locked -p kdown-core -p kdown-ffi --features vendored-openssl
./gradlew :app:exportDependencyInventory --no-daemon
python3 scripts/generate-notices.py
KDOWN_SIGNING_PROPERTIES=/private/path/key.properties \
  bash scripts/build-android.sh :app:testDebugUnitTest :app:assembleRelease
python3 scripts/verify-apk.py app/build/outputs/apk/release/app-release.apk
python3 scripts/verify-optimization.py
```

证书公开指纹位于 `docs/signing-certificate.sha256`；私钥和密码在仓库外保存，禁止提交。首次自建项目可使用 `scripts/create-signing-key.py --directory <新的私有目录>`，它拒绝覆盖已有目录。官方后续版本始终复用原签名，否则不能覆盖升级。

APK 验证包含包名、版本、arm64 单架构、release 非调试、签名指纹、全部 native ELF/ZIP 16KB 对齐、18 个 Rust JNI 入口，及不存在旧引擎/Flutter 重复库。

R8 已在 1.0.0 开启；1.0.1 显式启用 full mode，并增加优化产物门禁。`verify-optimization.py` 核对当前 APK 版本、优化配置、实际混淆映射、裁剪类和未使用资源报告。发布时保留 `app/build/outputs/mapping/release/` 用于崩溃还原；云端存为 workflow artifact，不增加公开 Release 的附件数量。

## 真机专项

验收前用 `adb devices -l` 确认设备，所有安装及 instrumentation 显式带 serial。

```sh
./gradlew -PkdownReleaseInstrumentation=true \
  :app:assembleReleaseTest :app:assembleReleaseTestAndroidTest --no-daemon
adb -s SERIAL install -r app/build/outputs/apk/releaseTest/app-releaseTest.apk
adb -s SERIAL install -r app/build/outputs/apk/androidTest/releaseTest/app-releaseTest-androidTest.apk
adb -s SERIAL shell am instrument -w -r \
  -e class dev.kdown.android.RustQueueInstrumentationTest#queueDownloadsLoopbackHttpThroughRust \
  dev.kdown.android.releaseTest.test/androidx.test.runner.AndroidJUnitRunner
```

ReleaseTest 使用独立包名与测试保留规则，不等同于正式 APK；正式包仍需实际启动与下载验证。参数化公网/P2P/目录授权测试缺少前置环境时会跳过，不计为通过。

## GitHub 手动流程

`.github/workflows/release.yml` 只有 `workflow_dispatch`，无 push/tag 自动触发。

仓库 Actions secrets：`KDOWN_KEYSTORE_BASE64`、`KDOWN_STORE_PASSWORD`、`KDOWN_KEY_PASSWORD`。alias 为 `kdown-release`；密钥在运行器临时目录解码，验证公开证书指纹后才允许发布。

1. 更新 `app/build.gradle.kts` 的 versionName/versionCode、根 Cargo 版本与锁文件，补 `docs/releases/<version>.md`。
2. 测试、中文提交并推送，创建对应 `v<version>` 标签。
3. 明确要求打包/发版时手动触发；`publish=false` 只构建 artifact，`publish=true` 必须从该版本 tag 运行。
4. 正式 Release 只上传 `KDown-<version>-android-arm64-v8a.apk`，不创建校验表格；GitHub 自动附带源码归档。
5. 回读远端 commit/tag、Release 状态、资产名称与文件摘要。已有发布不自动覆盖。

应用更新仅接受本仓库非草稿、非预发布的 `vX.Y.Z` 和准确名称/来源的 arm64 APK，不向正式用户推荐 Alpha 或其他项目安装包。
