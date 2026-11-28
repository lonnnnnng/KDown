#!/usr/bin/env bash
set -euo pipefail

# 作者: long；每次构建先从当前 Rust 源码生成 JNI，避免重命名后意外打入旧包导出符号。
ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
SDK_DIR="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}}"
export ANDROID_HOME="$SDK_DIR"
export ANDROID_NDK_HOME="${ANDROID_NDK_HOME:-$SDK_DIR/ndk/28.2.13676358}"
if [[ ! -d "$ANDROID_NDK_HOME" ]]; then
  echo "Missing Android NDK: $ANDROID_NDK_HOME" >&2
  exit 1
fi
cd "$ROOT_DIR"
cargo ndk --target arm64-v8a --platform 24 -o app/src/main/jniLibs \
  build --locked --release -p kdown-android --features vendored-openssl
if [[ $# -eq 0 ]]; then set -- :app:assembleDebug; fi
./gradlew "$@" --no-daemon
