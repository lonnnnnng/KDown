# KDown

<img src="artwork/kdown-icon.png" width="112" alt="KDown application icon">

[中文](README.md)

KDown is an Android multi-protocol downloader built with Kotlin, Jetpack Compose and Rust, extracted from the Kotlin rewrite of [FluxDown](https://github.com/lonnnnnng/fluxdown).

**[Download 1.0.1](https://github.com/lonnnnnng/KDown/releases/tag/v1.0.1)** · Android 7+ · arm64-v8a only

1.0.1 introduces an original K/download-arrow icon with adaptive and monochrome variants, unifies the application name, and verifies R8 optimization, obfuscation and resource shrinking before release. The signing certificate is unchanged for in-place upgrades from 1.0.0.

HTTP(S), WebDAV(S), FTP(S), SFTP, SMB, HLS, Torrent and Magnet use the Rust engine. ed2k hands off to an external Android app. Features include file selection before Torrent task creation, pause/resume, concurrency, retries, speed limits, QR scanning, storage selection, encrypted credentials, light/dark themes and release checks.

The independent application ID is `dev.kdown.android`, with a new release certificate. KDown can coexist with FluxDown; old tasks, settings and storage permissions are not automatically imported. This repository contains Android and its three Rust crates only, with no Flutter, desktop or CLI release artifacts.

Use JDK 17, SDK 36, Build Tools 36.0.0, NDK 28.2.13676358, Rust stable and cargo-ndk 4.1.2:

```sh
rustup target add aarch64-linux-android
cargo install cargo-ndk --version 4.1.2 --locked
bash scripts/build-android.sh :app:assembleDebug :app:testDebugUnitTest
```

Release builds require a private signing properties file via `KDOWN_SIGNING_PROPERTIES`. They never fall back to debug signing. See [build and release instructions](docs/releasing.md). GitHub Actions runs only via manual dispatch; pushes and tags do not trigger builds.

[Current verification](docs/verification-1.0.1.md) · [1.0.0 verification](docs/verification-1.0.0.md) · [Provenance](docs/provenance.md) · [MIT license](LICENSE) · [Dependencies](docs/third-party-licenses.md)
