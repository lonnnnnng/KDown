# KDown 1.0.0 验证记录

日期：2026-11-28。作者：long。

## 构建与身份

- 独立工作区：KDown 根目录 Gradle 工程，仅包含 Android 和 `kdown-core` / `kdown-ffi` / `kdown-android`。
- 应用名 `KDown`、applicationId/namespace `dev.kdown.android`、版本 `1.0.0` / versionCode `1`。
- 当前源码重新生成 JNI，18 个 `Java_dev_kdown_android_core_RustCoreBridge_*` 导出齐全。
- 正式签名为 KDown 新生成的 RSA 4096 证书，非 FluxDown、非 debug 签名。公开 SHA-256：`c52a2c042a1d1d28ee88ac76d59fef266807ed40b0ebc061a2e95ce3ffb1b850`。
- 缺签名时 `:app:requireReleaseSigning` 按预期失败，不自动回退 debug 证书。
- Release 启用 R8、资源收缩；仅 arm64-v8a，APK ZIP 对齐及全部 native 库 ELF LOAD 段均满足 16KB。
- 唯一引擎库 `libkdown_android.so`，没有 Flutter 或重复的 FFI 动态库。
- 最终 APK 24.91 MiB，SHA-256：`8668b95e8e04645f10f45935e3c16da30dc271baf769513f5109dbf4e441e028`。

## 自动化

| 范围 | 结果 |
| --- | --- |
| Rust core | 124 通过，0 失败 |
| Rust FFI | 14 通过，0 失败 |
| Android JVM / Robolectric | 56 通过，0 失败，0 跳过 |
| Debug 测试编译、Release/ReleaseTest APK 构建 | 通过；ReleaseTest 目标与测试 APK 均经过 R8 |
| 缺少签名门禁 | 按预期拒绝正式构建 |
| APK 身份、证书、JNI、ABI、16KB | 全部通过 |

更新检查用例覆盖：当前版本来自 APK、稳定版优先、忽略 draft/prerelease、错误架构或错误资源域名、无 APK 发行记录、版本相同与不降级。

## Redmi Note 8 Pro 专项

设备 `wsvwypiz7xwslvl7`，Android 16 / API 36。所有 ADB 命令显式指定 serial，另一台 POCO 未操作。

独立 `dev.kdown.android.releaseTest` 包运行 9 项：

1. 新包名/应用名/Rust 1.0.0/ABI 1 与 12 类协议识别。
2. R8 后 instrumentation 必需类型可解析。
3. HTTP 真实回环下载及产物字节一致。
4. 陈旧断点遇 HTTP 416 后恢复下载。
5. HTTP 临时失败按设置重试。
6. 队列暂停/继续保留有效下载进度。
7. HLS 下载指定音轨。
8. Activity 不在前台时服务合流所选音轨。
9. metadata 取消后不重新弹框、不覆盖新草稿。

结果 `OK (9 tests)`，无失败或跳过。ReleaseTest 有额外测试保留规则，不能当作正式 APK 的完整功能验收。

## 正式 APK 实际运行

- 新签名 Release 可安装、启动，与原 FluxDown 同时存在，原任务/设置没有被覆盖。
- 设置显示 `v1.0.0 · Rust 1.0.0`。
- 通过系统目录选择器授权 `/sdcard/Download/KDown-Verification`，设置回显正常。
- 新建真实 HTTP 任务、显示进度与网速、完成后显示完成时间与大小；自动命名为 `video_only.ts`。
- 产物 187624 B，SHA-256 与仓库测试媒体完全一致：`e23362f8ff3abe2ed77929daf01dca066fa45b05ea2ecbce87d7b8a0ae0efbb1`。
- 下载源 `http://127.0.0.1:59872/video_only.ts` 是电脑临时 HTTP 服务经 USB reverse 映射到手机，服务端限速 8192 B/s 用于观察 UI，不属于吞吐性能结论。
- 系统分享面板成功读取该文件；没有向任何联系人或应用发送文件。
- 本轮 crash buffer 无崩溃记录。

截图见 README；原始日志、包摘要和更多截图保存在本地 `artifacts/verification-1.0.0/`，不把本机路径与设备运行数据混入发行包。

## 验证边界

本轮重点验证独立身份、签名、Rust 连接与关键下载流程。未重跑 KDown 新包的全部协议真实下载、公网 Torrent/Magnet 完成、二维码相机实拍、长期后台和极端存储场景；原项目历史测试不计为本轮全部通过。ed2k 依旧是外部客户端移交，不是内建下载器。

GitHub Actions 仅手动触发，本轮使用本机签名构建并发布已实测的 APK，未运行云端 workflow；手动流程已配置专用 secrets。
