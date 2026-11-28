#!/usr/bin/env python3
"""作者: long；从当前解析依赖生成公开清单及 Rust 许可证原文，避免携带其他平台的过期清单。"""
import json
import os
from pathlib import Path
import subprocess
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parent.parent
metadata = json.loads(subprocess.check_output([
    "cargo", "metadata", "--locked", "--format-version", "1", "--filter-platform", "aarch64-linux-android",
    "--features", "kdown-android/vendored-openssl",
], cwd=ROOT, text=True))
nodes = {node["id"]: node for node in metadata["resolve"]["nodes"]}
packages = {package["id"]: package for package in metadata["packages"]}
pending = [key for key, value in packages.items() if value["name"] == "kdown-android"]
visited = set()
while pending:
    key = pending.pop()
    if key in visited:
        continue
    visited.add(key)
    pending.extend(nodes[key]["dependencies"])

lines = ["# KDown 第三方依赖\n", "作者：long。由当前 Android Release 依赖与 Android Rust 依赖解析生成。",
    "Rust 许可证原文随 APK 的 assets/THIRD_PARTY_LICENSES.txt 一起提供；未自动找到正文的项标注为上游链接。",
    "Android 条目依据解析的 Maven POM；未声明许可的项目需查看链接中的条款，本清单不冒充完整法律审计。\n",
    "## Rust\n", "| 名称 | 版本 | 许可 | 来源 |", "| --- | --- | --- | --- |"]
texts = [(ROOT / "LICENSE").read_text()]
for package in sorted((packages[key] for key in visited if packages[key]["source"]), key=lambda item: (item["name"], item["version"])):
    name, version = package["name"], package["version"]
    license_name = package["license"] or "查看上游"
    link = package.get("repository") or f"https://crates.io/crates/{name}/{version}"
    lines.append(f"| {name} | {version} | {license_name} | [上游]({link}) |")
    directory = Path(package["manifest_path"]).parent
    files = {p for p in directory.iterdir() if p.is_file() and p.name.upper().startswith(("LICENSE", "LICENCE", "COPYING", "NOTICE", "COPYRIGHT"))}
    if package.get("license_file"):
        files.add(directory / package["license_file"])
    texts.append(f"\n\n===== {name} {version} | {license_name} | {link} =====\n")
    for path in sorted(files):
        if path.is_file():
            texts.append(path.read_text(errors="replace"))

lines.extend(["\n## Android\n", "| 依赖 | 许可（POM） |", "| --- | --- |"])
cache = Path(os.environ.get("GRADLE_USER_HOME", Path.home() / ".gradle")) / "caches/modules-2/files-2.1"
for module in json.loads((ROOT / "app/build/dependency-inventory.json").read_text()):
    group, name, version = (module[key] for key in ("group", "name", "version"))
    poms = list((cache / group / name / version).glob("*/*.pom"))
    licenses = []
    for path in poms:
        root = ET.parse(path).getroot()
        for item in root.findall("{*}licenses/{*}license"):
            label = item.findtext("{*}name", "查看条款")
            url = item.findtext("{*}url", "")
            licenses.append(f"[{label}]({url})" if url else label)
    base = "https://dl.google.com/dl/android/maven2" if group.startswith(("androidx.", "com.google.android", "com.google.mlkit")) else "https://repo.maven.apache.org/maven2"
    url = f"{base}/{group.replace('.', '/')}/{name}/{version}/{name}-{version}.pom"
    lines.append(f"| [{group}:{name}:{version}]({url}) | {'; '.join(dict.fromkeys(licenses)) or 'POM 未声明，查看上游条款'} |")
notices = "\n".join(lines) + "\n"
(ROOT / "docs/third-party-licenses.md").write_text(notices)
assets = ROOT / "app/src/main/assets"
assets.mkdir(exist_ok=True)
(assets / "THIRD_PARTY_LICENSES.txt").write_text(notices + "\n" + "\n".join(texts))
print("Generated Rust and Android dependency notices")
