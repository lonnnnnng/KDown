# KDown 1.0.1 验证记录

日期：2026-11-28。作者：long。

## 交付变化

- 统一应用标签资源 `app_name=KDown`，任务页和下载通知复用同一名称；通知渠道说明移除 Kotlin 后缀。
- 原创矢量 K / 下载箭头图标，蓝白配色；新增普通/圆形 adaptive 图标、Android 13+ monochrome、mdpi 到 xxxhdpi 位图。
- 图标源文件、预览及生成命令位于 [artwork](../artwork/README.md)。图标由本地矢量工具制作，不是 AI 生图结果。
- versionName `1.0.1`、versionCode `2`、Rust `1.0.1`；沿用 `dev.kdown.android` 与 1.0.0 签名。

## R8 与资源压缩

`1.0.0` 已启用 `isMinifyEnabled`、`isShrinkResources` 和 `proguard-android-optimize.txt`。本版显式设置 `android.enableR8.fullMode=true`，增加实际构建输出验证，而不是把已有功能描述为首次启用。

最终 `1.0.1` 产物证据：

| 检查 | 结果 |
| --- | --- |
| R8 编译器 | `mapping.txt` 标明 R8 `8.11.18` |
| 优化配置 | 无全局 `-dontshrink`、`-dontoptimize`、`-dontobfuscate` |
| 代码混淆 | `dev.kdown.android.data.KotlinSettings -> y3.c` |
| 代码裁剪 | `InstrumentationHooks` 位于 `usage.txt` 裁剪清单 |
| JNI | `RustCoreBridge` 原名保留，18 个 native 入口全部存在 |
| 资源裁剪 | `resources.txt` 的未使用资源清单有 299 项 |
| 发布门禁 | `scripts/verify-optimization.py` 与 `scripts/verify-apk.py` 均通过 |

R8 报告保存在本地版本化验证目录；手动 workflow 将报告作为 Actions artifact 保留，不增加公开 Release 附件。现有 AGP 为 8.11.1，本轮未升级 AGP，也未配置仅更新 AGP 才支持的 optimized resource shrinking 选项。

## 构建与测试

- JNI 由当前 Rust 1.0.1 源码重新编译；Android Release 经 R8 与资源压缩构建成功。
- JVM / Robolectric：56 项通过，0 失败、0 跳过。
- Redmi Note 8 Pro `wsvwypiz7xwslvl7` / Android 16：ReleaseTest 4 项通过，0 失败、0 跳过，覆盖独立身份与 12 类协议识别、R8 测试类型保留、HTTP 真下载、暂停/继续。
- ReleaseTest 有额外测试保留规则；最终正式 APK 另行安装启动，系统“应用信息”显示新 KDown 图标与名称，设置显示 `v1.0.1 · Rust 1.0.1`。
- 安装时设备报告本次为首次安装、队列为 0，因此本轮不声称验证了 1.0.0 旧数据的保留；已验证签名与包名一致，最终图标修订包可覆盖安装。
- 所有设备操作仅针对红米，另一台 POCO 未操作。验证期间临时锁定竖屏，结束恢复自动旋转。

## 图标验收

透明前景、圆形与方圆形、小尺寸及单色预览已检查。最外不透明标识距 108dp 画布中心约 32.77dp，位于 33dp 半径安全圆内；真机圆形蒙版无关键笔画裁切。

![图标预览](../artwork/icon-preview.png)

<img src="screenshots/1.0.1/system-app-icon.png" width="260" alt="红米系统应用信息中的 KDown 新图标和名称">

## 发行包

- `KDown-1.0.1-android-arm64-v8a.apk`，约 24.94 MiB；Android 7+、arm64-v8a。
- SHA-256：`1f265754d93796d20072e8854ef4eb79a0cc500a2fe3cc0e3d4bb45c3cf19c24`。
- 签名证书 SHA-256：`c52a2c042a1d1d28ee88ac76d59fef266807ed40b0ebc061a2e95ce3ffb1b850`，与 1.0.0 相同。
- 包名、版本、非调试、单 ABI、JNI、全部 native ELF 与 ZIP 16KB 对齐通过。

本轮没有重新执行全部协议真实下载、相机实拍、长期后台或不同品牌桌面的主题图标切换。单色资源已接入并检查预览，但未更改用户桌面主题来验收。历史协议验收不作为本版全部通过。

参考：[Android 自适应图标](https://developer.android.com/develop/ui/compose/system/icon_design_adaptive)、[R8 优化配置](https://developer.android.com/topic/performance/app-optimization/enable-app-optimization)，均于 2026-11-28 抓取正文核对。
