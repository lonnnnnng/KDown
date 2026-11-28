# KDown 应用图标

作者：long。2026-11-28 原创矢量设计。

白色 K 与右下下载箭头融合，蓝色从浅天蓝过渡到清晰的品牌蓝；只有轻微内部投影，没有字标、描边和外部装饰。自适应图标由桌面决定轮廓，不把外圆角烘焙进前景。

- `kdown-mark.svg`：唯一标识源，108 × 108 画布，标识原始约 48 × 52，绕中心缩至 92%，为圆形蒙版预留安全边距。
- `kdown-icon.svg`、`kdown-icon.png`：生成的完整图标，PNG 为 1024px。
- `kdown-icon-round.png`：圆形预览。
- `icon-preview.png`：小尺寸、圆形与单色效果。
- Android 26+：独立矢量背景与前景；33+ 增加 monochrome 层，普通和 roundIcon 都配置自适应资源。
- Android 24–25：mdpi 至 xxxhdpi 位图兼容，所有图片由同一矢量源生成。

生成工具是本地 SVG / CairoSVG / Pillow，不使用 AI 图像接口。设计规格为“蓝色底，白色 K 和下载箭头融合；边缘清晰、细节克制，小尺寸可辨认；前景透明、标识留在自适应安全区”。

修改 SVG 后，在隔离环境中重新生成（不影响 Android 构建依赖）：

```sh
python3 -m venv artifacts/icon-tools
artifacts/icon-tools/bin/pip install 'cairosvg==2.8.2' 'Pillow==12.0.0'
# macOS Homebrew Cairo；其他平台按本机 Cairo 安装位置设置
DYLD_FALLBACK_LIBRARY_PATH=/opt/homebrew/lib artifacts/icon-tools/bin/python scripts/generate-icons.py
```

规范参考：[Android 自适应图标](https://developer.android.com/develop/ui/compose/system/icon_design_adaptive)，2026-11-28 核对。SVG 和 Android 图形位于仓库内，生成资源随源码提交，普通构建不需要 CairoSVG。
