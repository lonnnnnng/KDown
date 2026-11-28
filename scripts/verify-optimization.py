#!/usr/bin/env python3
"""作者: long；同时核对正式配置与 R8 输出，不把只打开开关当作代码优化和资源裁剪已经生效。"""
import json
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parent.parent
source = (ROOT / "app/build.gradle.kts").read_text()
version = re.search(r'versionName = "([^"]+)"', source).group(1)
output = ROOT / "app/build/outputs"
metadata = json.loads((output / "apk/release/output-metadata.json").read_text())
assert all(element["versionName"] == version for element in metadata["elements"])
reports = output / "mapping/release"
configuration = (reports / "configuration.txt").read_text()
mapping = (reports / "mapping.txt").read_text()
usage = (reports / "usage.txt").read_text()
resources = (reports / "resources.txt").read_text(errors="replace")
assert "isMinifyEnabled = true" in source and "isShrinkResources = true" in source
assert 'getDefaultProguardFile("proguard-android-optimize.txt")' in source
assert not re.search(r"^\s*-(dontshrink|dontoptimize|dontobfuscate)\b", configuration, re.M)
assert "# compiler: R8" in mapping
renamed = re.search(r"^dev\.kdown\.android\.data\.KotlinSettings -> ([^:]+):", mapping, re.M)
assert renamed and renamed.group(1) != "dev.kdown.android.data.KotlinSettings"
assert "dev.kdown.android.core.RustCoreBridge -> dev.kdown.android.core.RustCoreBridge:" in mapping
assert "dev.kdown.android.platform.InstrumentationHooks" in usage
assert "Unused resources are:" in resources
unused = resources.split("Unused resources are:", 1)[1].splitlines()
count = len([line for line in unused if line.strip()])
assert count > 0
compiler = re.search(r"# compiler_version: ([^\n]+)", mapping).group(1)
print(f"KDown {version}: R8 {compiler}; optimization, obfuscation and resource shrinking verified")
print(f"KotlinSettings -> {renamed.group(1)}; JNI names retained; unused InstrumentationHooks removed")
print(f"Unused resource report entries: {count}")
