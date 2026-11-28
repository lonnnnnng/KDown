#!/usr/bin/env python3
"""作者: long；从唯一 SVG 标识生成 Android 前景、单色图标和旧系统位图，避免各密度图形漂移。"""
from pathlib import Path
import io
import re
import xml.etree.ElementTree as ET

import cairosvg
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parent.parent
RES = ROOT / "app/src/main/res"
ART = ROOT / "artwork"
SVG_NS = "http://www.w3.org/2000/svg"
ANDROID = "http://schemas.android.com/apk/res/android"
ET.register_namespace("android", ANDROID)
source_path = ET.parse(ART / "kdown-mark.svg").getroot().find(f"{{{SVG_NS}}}path")
path = source_path.attrib["d"]
transform = source_path.attrib["transform"]
translate_x, translate_y, scale = map(float, re.fullmatch(r"translate\(([\d.]+) ([\d.]+)\) scale\(([\d.]+)\)", transform).groups())

gradient = '''<linearGradient id="blue" x1="0" y1="0" x2="108" y2="108" gradientUnits="userSpaceOnUse"><stop stop-color="#28B8FA"/><stop offset="0.48" stop-color="#087CF0"/><stop offset="1" stop-color="#0757D6"/></linearGradient>'''
background = '<rect width="108" height="108" fill="url(#blue)"/>'
mark = f'<path fill="#FFFFFF" transform="{transform}" d="{path}"/>'
shadow = f'<g transform="translate(0 1.5)"><path fill="#003EA2" opacity="0.16" transform="{transform}" d="{path}"/></g>'
full_svg = f'<svg xmlns="{SVG_NS}" viewBox="0 0 108 108"><title>KDown</title><defs>{gradient}</defs>{background}{shadow}{mark}</svg>'
(ART / "kdown-icon.svg").write_text(full_svg + "\n")


def render(svg, size):
    return Image.open(io.BytesIO(cairosvg.svg2png(bytestring=svg.encode(), output_width=size, output_height=size))).convert("RGBA")


def legacy_icon(size, circle=False):
    # 作者: long；传统图标单独裁形，自适应前景不烘焙外轮廓，让桌面自行应用圆形或方圆形蒙版。
    working = size * 4
    image = render(full_svg, working)
    mask = Image.new("L", (working, working))
    draw = ImageDraw.Draw(mask)
    if circle:
        draw.ellipse((0, 0, working - 1, working - 1), fill=255)
    else:
        draw.rounded_rectangle((0, 0, working - 1, working - 1), radius=working * 0.23, fill=255)
    image.putalpha(mask)
    return image.resize((size, size), Image.Resampling.LANCZOS)


for density, size, foreground_size in [("mdpi", 48, 108), ("hdpi", 72, 162), ("xhdpi", 96, 216), ("xxhdpi", 144, 324), ("xxxhdpi", 192, 432)]:
    folder = RES / f"mipmap-{density}"
    folder.mkdir(parents=True, exist_ok=True)
    legacy_icon(size).save(folder / "ic_launcher.png", optimize=True)
    legacy_icon(size, circle=True).save(folder / "ic_launcher_round.png", optimize=True)
    render(f'<svg xmlns="{SVG_NS}" viewBox="0 0 108 108">{shadow}{mark}</svg>', foreground_size).save(folder / "ic_launcher_foreground.png", optimize=True)

drawable = RES / "drawable"
drawable.mkdir(exist_ok=True)
vector = ET.Element("vector", {f"{{{ANDROID}}}width": "108dp", f"{{{ANDROID}}}height": "108dp", f"{{{ANDROID}}}viewportWidth": "108", f"{{{ANDROID}}}viewportHeight": "108"})
# 作者: long；圆形蒙版最容易切掉 K 的右上角，围绕中心缩放保证前景与单色层在安全圆内。
safe_transform = {f"{{{ANDROID}}}translateX": str(translate_x), f"{{{ANDROID}}}translateY": str(translate_y), f"{{{ANDROID}}}scaleX": str(scale), f"{{{ANDROID}}}scaleY": str(scale)}
safe_group = ET.SubElement(vector, "group", safe_transform)
ET.SubElement(safe_group, "path", {f"{{{ANDROID}}}fillColor": "#FFFFFFFF", f"{{{ANDROID}}}pathData": path})
ET.indent(vector, space="    ")
ET.ElementTree(vector).write(drawable / "ic_launcher_monochrome.xml", encoding="utf-8", xml_declaration=True)
foreground = ET.Element("vector", dict(vector.attrib))
group = ET.SubElement(foreground, "group", dict(safe_transform, **{f"{{{ANDROID}}}translateY": str(translate_y + 1.5)}))
ET.SubElement(group, "path", {f"{{{ANDROID}}}fillColor": "#29003EA2", f"{{{ANDROID}}}pathData": path})
safe_group = ET.SubElement(foreground, "group", safe_transform)
ET.SubElement(safe_group, "path", {f"{{{ANDROID}}}fillColor": "#FFFFFFFF", f"{{{ANDROID}}}pathData": path})
ET.indent(foreground, space="    ")
ET.ElementTree(foreground).write(drawable / "ic_launcher_foreground.xml", encoding="utf-8", xml_declaration=True)
legacy_icon(1024).save(ART / "kdown-icon.png", optimize=True)
legacy_icon(512, circle=True).save(ART / "kdown-icon-round.png", optimize=True)

preview = Image.new("RGB", (1120, 420), "#EFF2F7")
icon = legacy_icon(300)
preview.paste(icon, (50, 60), icon)
icon = legacy_icon(200, circle=True)
preview.paste(icon, (420, 60), icon)
for index, size in enumerate([96, 64, 48, 32]):
    icon = legacy_icon(size)
    preview.paste(icon, (420 + index * 115, 310 - size // 2), icon)
mono_svg = f'<svg xmlns="{SVG_NS}" viewBox="0 0 108 108"><rect width="108" height="108" fill="#D7E5FF"/>{mark.replace("#FFFFFF", "#163E73")}</svg>'
mono = render(mono_svg, 200)
mask = Image.new("L", (200, 200)); ImageDraw.Draw(mask).ellipse((0, 0, 199, 199), fill=255)
mono.putalpha(mask)
preview.paste(mono, (750, 60), mono)
preview.save(ART / "icon-preview.png", optimize=True)
print("Generated KDown icon assets and size previews")
