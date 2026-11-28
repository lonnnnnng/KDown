#!/usr/bin/env python3
"""作者: long；发布前验证应用身份、签名、架构和 JNI，阻止错包进入正式 Release。"""
import argparse
from pathlib import Path
import os
import re
import subprocess
import tempfile
import zipfile


ROOT = Path(__file__).resolve().parent.parent


def run(*args):
    return subprocess.check_output([str(arg) for arg in args], text=True, stderr=subprocess.STDOUT)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("apk", type=Path)
    args = parser.parse_args()
    apk = args.apk.resolve(strict=True)
    sdk = Path(os.environ.get("ANDROID_HOME", Path.home() / "Library/Android/sdk"))
    build_tools = sdk / "build-tools/36.0.0"
    badging = run(build_tools / "aapt", "dump", "badging", apk)
    source = (ROOT / "app/build.gradle.kts").read_text()
    version = re.search(r'versionName = "([^"]+)"', source).group(1)
    code = re.search(r'versionCode = (\d+)', source).group(1)
    assert f"name='dev.kdown.android' versionCode='{code}' versionName='{version}'" in badging
    assert "application-label:'KDown'" in badging
    assert "application-debuggable" not in badging
    assert "native-code: 'arm64-v8a'" in badging
    certificate = run(build_tools / "apksigner", "verify", "--verbose", "--print-certs", apk)
    fingerprint = re.search(r"Signer #1 certificate SHA-256 digest: ([a-fA-F0-9]+)", certificate).group(1).lower()
    expected = (ROOT / "docs/signing-certificate.sha256").read_text().strip()
    assert fingerprint == expected, "APK signer does not match KDown release certificate"
    run(build_tools / "zipalign", "-c", "-P", "16", "-v", "4", apk)
    with zipfile.ZipFile(apk) as archive, tempfile.TemporaryDirectory(prefix="kdown-verify-") as directory:
        libs = [name for name in archive.namelist() if name.startswith("lib/") and name.endswith(".so")]
        assert libs and all(name.startswith("lib/arm64-v8a/") for name in libs), libs
        assert "lib/arm64-v8a/libkdown_android.so" in libs
        assert not any("fluxdown" in name or "kdown_ffi" in name or "flutter" in name for name in libs)
        ndk = Path(os.environ.get("ANDROID_NDK_HOME", sdk / "ndk/28.2.13676358"))
        readelf = next((ndk / "toolchains/llvm/prebuilt").glob("*/bin/llvm-readelf"))
        # 作者: long；ZIP 对齐不能代替 ELF 段对齐，所有 native 库都必须兼容 16KB 页面设备。
        for name in libs:
            library = Path(archive.extract(name, directory))
            headers = run(readelf, "-lW", library)
            loads = [line.split() for line in headers.splitlines() if line.strip().startswith("LOAD ")]
            assert loads and all(int(line[-1], 16) >= 16384 for line in loads), f"16KB ELF alignment failed: {name}"
            if library.name == "libkdown_android.so":
                symbols = run(readelf, "--dyn-syms", "--wide", library)
                methods = re.findall(r"external fun (\w+)\(", (ROOT / "app/src/main/java/dev/kdown/android/core/RustCoreBridge.kt").read_text())
                assert all(f"Java_dev_kdown_android_core_RustCoreBridge_{method}" in symbols for method in methods)
    print(f"Verified KDown {version} ({code}), arm64-v8a, release signer, JNI and 16KB alignment")
    print(f"APK size: {apk.stat().st_size / 1024 / 1024:.2f} MiB")
    print(f"Certificate SHA-256: {fingerprint}")


if __name__ == "__main__":
    main()
