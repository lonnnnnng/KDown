# KDown

<img src="artwork/kdown-icon.png" width="112" alt="KDown 应用图标">

[English](README.en.md)

KDown 是基于 Kotlin、Jetpack Compose 和 Rust 的 Android 多协议下载器，从 [FluxDown](https://github.com/lonnnnnng/fluxdown) 的 Kotlin 重构分支独立维护。界面和 Android 系统集成由 Kotlin 实现，协议、metadata 与队列使用 Rust。

**[下载 KDown 1.0.1](https://github.com/lonnnnnng/KDown/releases/tag/v1.0.1)** · Android 7.0 及以上 · 仅 `arm64-v8a`

1.0.1 换用原创 K / 下载箭头图标，支持自适应、圆形与单色主题；统一 KDown 名称，并为 R8 优化、混淆与资源裁剪增加发布检查。详见 [更新说明](docs/releases/1.0.1.md) 与 [验证记录](docs/verification-1.0.1.md)。

## 功能

- HTTP/HTTPS、WebDAV/WebDAVS、FTP/FTPS、SFTP、SMB、HLS、Torrent、Magnet；ed2k 通过 Android 移交外部客户端。
- Torrent/Magnet 先解析资源清单，选择文件后才建任务；支持完整文件路径、大小、目录详情和逐文件进度。
- HLS 清晰度与音轨选择、分片缓存恢复、MP4 合流和可选保留 TS。
- 下载队列、暂停/继续、重试、并发、线程与限速；默认并发 5、线程 16、重试 3，网速留空不限速。
- 二维码、剪贴板与链接识别；系统目录选择、文件打开/分享、前台下载通知与仅 Wi-Fi 策略。
- 明暗主题、紧凑任务列表、整行进度、悬浮 Dock、来源菜单与新建底部面板。
- 凭据加密保存、SFTP 主机密钥配置、中英界面、正式版本检查。

## 独立应用

应用名称 `KDown`，包名 `dev.kdown.android`，当前版本 `1.0.1`，沿用独立发布签名，可覆盖升级 1.0.0。
它可以与 FluxDown 同时安装，**不会覆盖或自动导入 FluxDown 的任务、设置与目录授权**。首次运行请重新选择下载保存位置。

本仓库只包含 Android 应用和必需的 Rust 引擎，没有 Flutter、桌面端或 CLI 发行包。Rust 引擎继续保留；拆分不意味着所有协议在新包上重新验收，具体范围见 [1.0.0 验证记录](docs/verification-1.0.0.md)。

## 界面截图

KDown 1.0.0 正式 APK，2026-11-28 在 Redmi Note 8 Pro 实拍。列表任务来自本轮真实 HTTP 下载。

| 任务 | 新建下载 | 设置 |
| --- | --- | --- |
| <img src="docs/screenshots/queue-dark.png" width="240" alt="KDown 任务"> | <img src="docs/screenshots/newtask-dark.png" width="240" alt="KDown 新建下载"> | <img src="docs/screenshots/settings-dark.png" width="240" alt="KDown 设置"> |

## 构建

依赖：JDK 17、Android SDK 36 / Build Tools 36.0.0、NDK 28.2.13676358、Rust stable（本地使用 1.99.0）、cargo-ndk 4.1.2。

```sh
rustup target add aarch64-linux-android
cargo install cargo-ndk --version 4.1.2 --locked
bash scripts/build-android.sh :app:assembleDebug :app:testDebugUnitTest
```

构建脚本先从当前 Rust 源码生成 JNI，再运行 Gradle。单独执行 Gradle 不会自动重新编译 Rust。原生库只包含 `arm64-v8a`，支持 16KB 页对齐；Release 开启 R8 完整优化、代码混淆与资源收缩，JNI 入口由最小规则保留。

正式版需要独立签名配置，缺失时构建失败，不回退 debug 证书：

```sh
KDOWN_SIGNING_PROPERTIES=/private/path/key.properties \
  bash scripts/build-android.sh :app:testDebugUnitTest :app:assembleRelease
python3 scripts/verify-apk.py app/build/outputs/apk/release/app-release.apk
python3 scripts/verify-optimization.py
```

模板见 [key.properties.example](key.properties.example)。自建 fork 应自行生成签名并更新公开指纹，不能签发官方 KDown 的升级包。官方密钥必须离线备份，不能提交到仓库。

## 项目结构

```text
app/                    Kotlin / Compose 应用与 Android 测试
crates/kdown-core/       协议、下载、存储与队列
crates/kdown-ffi/        JSON / C ABI 桥接层（静态链接）
crates/kdown-android/    Android JNI 动态库
scripts/                构建、签名生成与 APK 验证
docs/                   设计、发布、验证与来源说明
```

GitHub Actions 仅支持手动触发，普通提交、推送和 tag 不会运行。正式发布必须选择对应版本 tag；Release 仅上传一个 APK，源码压缩包由 GitHub 自动提供，不生成文件校验表格。

## 来源与许可

项目代码采用 [MIT](LICENSE)。独立仓库导入了 FluxDown `android-kotlin-migration` 分支及 2026-11-28 工作区中的 Kotlin UI 和下载修复，保留原作者版权，详见 [来源说明](docs/provenance.md) 和 [第三方依赖](docs/third-party-licenses.md)。
