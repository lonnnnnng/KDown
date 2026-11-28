# KDown 第三方依赖

作者：long。由当前 Android Release 依赖与 Android Rust 依赖解析生成。
Rust 许可证原文随 APK 的 assets/THIRD_PARTY_LICENSES.txt 一起提供；未自动找到正文的项标注为上游链接。
Android 条目依据解析的 Maven POM；未声明许可的项目需查看链接中的条款，本清单不冒充完整法律审计。

## Rust

| 名称 | 版本 | 许可 | 来源 |
| --- | --- | --- | --- |
| adler2 | 2.0.1 | 0BSD OR MIT OR Apache-2.0 | [上游](https://github.com/oyvindln/adler2) |
| aead | 0.6.0-rc.10 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| aes | 0.8.4 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/block-ciphers) |
| aes | 0.9.0-rc.4 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/block-ciphers) |
| aes-gcm | 0.11.0-rc.3 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/AEADs) |
| aho-corasick | 1.1.4 | Unlicense OR MIT | [上游](https://github.com/BurntSushi/aho-corasick) |
| allocator-api2 | 0.2.21 | MIT OR Apache-2.0 | [上游](https://github.com/zakarumych/allocator-api2) |
| android_system_properties | 0.1.5 | MIT/Apache-2.0 | [上游](https://github.com/nical/android_system_properties) |
| anyhow | 1.0.102 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/anyhow) |
| arc-swap | 1.9.1 | MIT OR Apache-2.0 | [上游](https://github.com/vorner/arc-swap) |
| assert_cfg | 0.1.0 | Zlib | [上游](https://github.com/rodrimati1992/assert_cfg/) |
| async-compression | 0.4.42 | MIT OR Apache-2.0 | [上游](https://github.com/Nullus157/async-compression) |
| async-stream | 0.3.6 | MIT | [上游](https://github.com/tokio-rs/async-stream) |
| async-stream-impl | 0.3.6 | MIT | [上游](https://github.com/tokio-rs/async-stream) |
| async-trait | 0.1.89 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/async-trait) |
| atomic-waker | 1.1.2 | Apache-2.0 OR MIT | [上游](https://github.com/smol-rs/atomic-waker) |
| autocfg | 1.5.1 | Apache-2.0 OR MIT | [上游](https://github.com/cuviper/autocfg) |
| aws-lc-rs | 1.17.0 | ISC AND (Apache-2.0 OR ISC) | [上游](https://github.com/aws/aws-lc-rs) |
| aws-lc-sys | 0.41.0 | ISC AND (Apache-2.0 OR ISC) AND Apache-2.0 AND MIT AND BSD-3-Clause AND (Apache-2.0 OR ISC OR MIT) AND (Apache-2.0 OR ISC OR MIT-0) | [上游](https://github.com/aws/aws-lc-rs) |
| backoff | 0.4.0 | MIT/Apache-2.0 | [上游](https://github.com/ihrwein/backoff) |
| base64 | 0.22.1 | MIT OR Apache-2.0 | [上游](https://github.com/marshallpierce/rust-base64) |
| bincode | 1.3.3 | MIT | [上游](https://github.com/servo/bincode) |
| bincode | 2.0.1 | MIT | [上游](https://github.com/bincode-org/bincode) |
| bincode_derive | 2.0.1 | MIT | [上游](https://github.com/bincode-org/bincode) |
| bitflags | 2.11.1 | MIT OR Apache-2.0 | [上游](https://github.com/bitflags/bitflags) |
| bitvec | 1.0.1 | MIT | [上游](https://github.com/bitvecto-rs/bitvec) |
| block-buffer | 0.10.4 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| block-buffer | 0.12.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| block-padding | 0.3.3 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| bs58 | 0.5.1 | MIT/Apache-2.0 | [上游](https://github.com/Nullus157/bs58-rs) |
| bstr | 1.12.1 | MIT OR Apache-2.0 | [上游](https://github.com/BurntSushi/bstr) |
| byteorder | 1.5.0 | Unlicense OR MIT | [上游](https://github.com/BurntSushi/byteorder) |
| bytes | 1.11.1 | MIT | [上游](https://github.com/tokio-rs/bytes) |
| cbc | 0.1.2 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/block-modes) |
| cc | 1.2.63 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/cc-rs) |
| ccm | 0.6.0-rc.3 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/AEADs) |
| cesu8 | 1.1.0 | Apache-2.0/MIT | [上游](https://github.com/emk/cesu8-rs) |
| cfg-if | 1.0.4 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/cfg-if) |
| cfg_aliases | 0.2.1 | MIT | [上游](https://github.com/katharostech/cfg_aliases) |
| chrono | 0.4.44 | MIT OR Apache-2.0 | [上游](https://github.com/chronotope/chrono) |
| cipher | 0.4.4 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| cipher | 0.5.2 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| cmac | 0.8.0-rc.5 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/MACs) |
| cmake | 0.1.58 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/cmake-rs) |
| cmov | 0.5.4 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/utils) |
| combine | 4.6.7 | MIT | [上游](https://github.com/Marwes/combine) |
| compression-codecs | 0.4.38 | MIT OR Apache-2.0 | [上游](https://github.com/Nullus157/async-compression) |
| compression-core | 0.4.32 | MIT OR Apache-2.0 | [上游](https://github.com/Nullus157/async-compression) |
| const-oid | 0.10.2 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/formats) |
| const_panic | 0.2.15 | Zlib | [上游](https://github.com/rodrimati1992/const_panic/) |
| cpubits | 0.1.1 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| cpufeatures | 0.2.17 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| cpufeatures | 0.3.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| crc32fast | 1.5.0 | MIT OR Apache-2.0 | [上游](https://github.com/srijs/rust-crc32fast) |
| crossbeam-utils | 0.8.21 | MIT OR Apache-2.0 | [上游](https://github.com/crossbeam-rs/crossbeam) |
| crypto-common | 0.1.7 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| crypto-common | 0.2.2 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| ctr | 0.10.1 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/block-modes) |
| ctutils | 0.4.2 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/utils) |
| darling | 0.23.0 | MIT | [上游](https://github.com/TedDriggs/darling) |
| darling_core | 0.23.0 | MIT | [上游](https://github.com/TedDriggs/darling) |
| darling_macro | 0.23.0 | MIT | [上游](https://github.com/TedDriggs/darling) |
| dashmap | 6.2.1 | MIT | [上游](https://github.com/xacrimon/dashmap) |
| data-encoding | 2.11.0 | MIT | [上游](https://github.com/ia0/data-encoding) |
| dbl | 0.5.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| deranged | 0.5.8 | MIT OR Apache-2.0 | [上游](https://github.com/jhpratt/deranged) |
| digest | 0.10.7 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| digest | 0.11.3 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| directories | 6.0.0 | MIT OR Apache-2.0 | [上游](https://github.com/soc/directories-rs) |
| dirs-sys | 0.5.0 | MIT OR Apache-2.0 | [上游](https://github.com/dirs-dev/dirs-sys-rs) |
| displaydoc | 0.2.6 | MIT OR Apache-2.0 | [上游](https://github.com/yaahc/displaydoc) |
| dunce | 1.0.5 | CC0-1.0 OR MIT-0 OR Apache-2.0 | [上游](https://gitlab.com/kornelski/dunce) |
| dyn-clone | 1.0.20 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/dyn-clone) |
| either | 1.16.0 | MIT OR Apache-2.0 | [上游](https://github.com/rayon-rs/either) |
| equivalent | 1.0.2 | Apache-2.0 OR MIT | [上游](https://github.com/indexmap-rs/equivalent) |
| errno | 0.3.14 | MIT OR Apache-2.0 | [上游](https://github.com/lambda-fairy/rust-errno) |
| fastrand | 2.4.1 | Apache-2.0 OR MIT | [上游](https://github.com/smol-rs/fastrand) |
| find-msvc-tools | 0.1.9 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/cc-rs) |
| flate2 | 1.1.9 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/flate2-rs) |
| foldhash | 0.2.0 | Zlib | [上游](https://github.com/orlp/foldhash) |
| form_urlencoded | 1.2.2 | MIT OR Apache-2.0 | [上游](https://github.com/servo/rust-url) |
| fs_extra | 1.3.0 | MIT | [上游](https://github.com/webdesus/fs_extra) |
| funty | 2.0.0 | MIT | [上游](https://github.com/myrrlyn/funty) |
| futures | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-channel | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-core | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-executor | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-io | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-macro | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-sink | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-task | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| futures-timer | 3.0.4 | MIT/Apache-2.0 | [上游](https://github.com/async-rs/futures-timer) |
| futures-util | 0.3.32 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/futures-rs) |
| generic-array | 0.12.4 | MIT | [上游](https://github.com/fizyk20/generic-array.git) |
| generic-array | 0.14.7 | MIT | [上游](https://github.com/fizyk20/generic-array.git) |
| getrandom | 0.2.17 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/getrandom) |
| getrandom | 0.3.4 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/getrandom) |
| getrandom | 0.4.2 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/getrandom) |
| ghash | 0.6.0 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/universal-hashes) |
| governor | 0.10.4 | MIT | [上游](https://github.com/boinkor-net/governor.git) |
| hashbrown | 0.12.3 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/hashbrown) |
| hashbrown | 0.14.5 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/hashbrown) |
| hashbrown | 0.16.1 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/hashbrown) |
| hashbrown | 0.17.1 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/hashbrown) |
| hex | 0.4.3 | MIT OR Apache-2.0 | [上游](https://github.com/KokaKiwi/rust-hex) |
| hmac | 0.13.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/MACs) |
| http | 1.4.1 | MIT OR Apache-2.0 | [上游](https://github.com/hyperium/http) |
| http-body | 1.0.1 | MIT | [上游](https://github.com/hyperium/http-body) |
| http-body-util | 0.1.3 | MIT | [上游](https://github.com/hyperium/http-body) |
| httparse | 1.10.1 | MIT OR Apache-2.0 | [上游](https://github.com/seanmonstar/httparse) |
| hybrid-array | 0.4.12 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/hybrid-array) |
| hyper | 1.10.1 | MIT | [上游](https://github.com/hyperium/hyper) |
| hyper-rustls | 0.27.9 | Apache-2.0 OR ISC OR MIT | [上游](https://github.com/rustls/hyper-rustls) |
| hyper-util | 0.1.20 | MIT | [上游](https://github.com/hyperium/hyper-util) |
| iana-time-zone | 0.1.65 | MIT OR Apache-2.0 | [上游](https://github.com/strawlab/iana-time-zone) |
| icu_collections | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| icu_locale_core | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| icu_normalizer | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| icu_normalizer_data | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| icu_properties | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| icu_properties_data | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| icu_provider | 2.2.0 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| ident_case | 1.0.1 | MIT/Apache-2.0 | [上游](https://github.com/TedDriggs/ident_case) |
| idna | 1.1.0 | MIT OR Apache-2.0 | [上游](https://github.com/servo/rust-url/) |
| idna_adapter | 1.2.2 | Apache-2.0 OR MIT | [上游](https://github.com/hsivonen/idna_adapter) |
| indexmap | 1.9.3 | Apache-2.0 OR MIT | [上游](https://github.com/bluss/indexmap) |
| indexmap | 2.14.0 | Apache-2.0 OR MIT | [上游](https://github.com/indexmap-rs/indexmap) |
| inout | 0.1.4 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| inout | 0.2.2 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/utils) |
| instant | 0.1.13 | BSD-3-Clause | [上游](https://github.com/sebcrozet/instant) |
| intervaltree | 0.2.7 | MIT | [上游](https://github.com/main--/rust-intervaltree) |
| ipnet | 2.12.0 | MIT OR Apache-2.0 | [上游](https://github.com/krisprice/ipnet) |
| is-docker | 0.2.0 | MIT | [上游](https://github.com/TheLarkInn/is-docker) |
| is-wsl | 0.4.0 | MIT | [上游](https://github.com/TheLarkInn/is-wsl) |
| itertools | 0.14.0 | MIT OR Apache-2.0 | [上游](https://github.com/rust-itertools/itertools) |
| itoa | 1.0.18 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/itoa) |
| jni | 0.21.1 | MIT/Apache-2.0 | [上游](https://github.com/jni-rs/jni-rs) |
| jni-sys | 0.3.1 | MIT OR Apache-2.0 | [上游](https://github.com/jni-rs/jni-sys) |
| jni-sys | 0.4.1 | MIT OR Apache-2.0 | [上游](https://github.com/jni-rs/jni-sys) |
| jni-sys-macros | 0.4.1 | MIT OR Apache-2.0 | [上游](https://github.com/jni-rs/jni-sys) |
| jobserver | 0.1.34 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/jobserver-rs) |
| lazy-regex | 3.6.0 | MIT | [上游](https://github.com/Canop/lazy-regex) |
| lazy-regex-proc_macros | 3.6.0 | MIT | [上游](https://github.com/Canop/lazy-regex/tree/main/src/proc_macros) |
| lazy_static | 1.5.1 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang-nursery/lazy-static.rs) |
| leaky-bucket | 1.1.2 | MIT OR Apache-2.0 | [上游](https://github.com/udoprog/leaky-bucket) |
| libc | 0.2.186 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/libc) |
| librqbit | 8.1.1 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-bencode | 3.1.0 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-buffers | 4.2.0 | Apache-2.0 | [上游](https://crates.io/crates/librqbit-buffers/4.2.0) |
| librqbit-clone-to-owned | 3.0.1 | Apache-2.0 | [上游](https://crates.io/crates/librqbit-clone-to-owned/3.0.1) |
| librqbit-core | 5.0.0 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-dht | 5.3.1 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-peer-protocol | 4.3.0 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-sha1-wrapper | 4.1.0 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-tracker-comms | 3.0.0 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| librqbit-upnp | 1.0.0 | Apache-2.0 | [上游](https://github.com/ikatson/rqbit) |
| libssh2-sys | 0.3.1 | MIT OR Apache-2.0 | [上游](https://github.com/alexcrichton/ssh2-rs) |
| libz-sys | 1.1.28 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/libz-sys) |
| linux-raw-sys | 0.12.1 | Apache-2.0 WITH LLVM-exception OR Apache-2.0 OR MIT | [上游](https://github.com/sunfishcode/linux-raw-sys) |
| litemap | 0.8.2 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| lock_api | 0.4.14 | MIT OR Apache-2.0 | [上游](https://github.com/Amanieu/parking_lot) |
| log | 0.4.30 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/log) |
| lru-slab | 0.1.2 | MIT OR Apache-2.0 OR Zlib | [上游](https://github.com/Ralith/lru-slab) |
| lz4_flex | 0.13.1 | MIT | [上游](https://github.com/pseitz/lz4_flex) |
| m3u8-rs | 6.0.0 | MIT | [上游](https://github.com/rutgersc/m3u8-rs) |
| md-5 | 0.11.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/hashes) |
| md4 | 0.11.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/hashes) |
| memchr | 2.8.1 | Unlicense OR MIT | [上游](https://github.com/BurntSushi/memchr) |
| memmap2 | 0.9.10 | MIT OR Apache-2.0 | [上游](https://github.com/RazrFalcon/memmap2-rs) |
| mime | 0.3.17 | MIT OR Apache-2.0 | [上游](https://github.com/hyperium/mime) |
| mime_guess | 2.0.5 | MIT | [上游](https://github.com/abonander/mime_guess) |
| minimal-lexical | 0.2.1 | MIT/Apache-2.0 | [上游](https://github.com/Alexhuszagh/minimal-lexical) |
| miniz_oxide | 0.8.9 | MIT OR Zlib OR Apache-2.0 | [上游](https://github.com/Frommi/miniz_oxide/tree/master/miniz_oxide) |
| mio | 1.2.1 | MIT | [上游](https://github.com/tokio-rs/mio) |
| network-interface | 2.0.5 | MIT OR Apache-2.0 | [上游](https://github.com/EstebanBorai/network-interface) |
| nom | 7.1.3 | MIT | [上游](https://github.com/Geal/nom) |
| nonzero_ext | 0.3.0 | Apache-2.0 | [上游](https://github.com/antifuchs/nonzero_ext) |
| num | 0.2.1 | MIT/Apache-2.0 | [上游](https://github.com/rust-num/num) |
| num-complex | 0.2.4 | MIT/Apache-2.0 | [上游](https://github.com/rust-num/num-complex) |
| num-conv | 0.2.2 | MIT OR Apache-2.0 | [上游](https://github.com/jhpratt/num-conv) |
| num-integer | 0.1.46 | MIT OR Apache-2.0 | [上游](https://github.com/rust-num/num-integer) |
| num-iter | 0.1.45 | MIT OR Apache-2.0 | [上游](https://github.com/rust-num/num-iter) |
| num-rational | 0.2.4 | MIT/Apache-2.0 | [上游](https://github.com/rust-num/num-rational) |
| num-traits | 0.2.19 | MIT OR Apache-2.0 | [上游](https://github.com/rust-num/num-traits) |
| num_enum | 0.7.6 | BSD-3-Clause OR MIT OR Apache-2.0 | [上游](https://github.com/illicitonion/num_enum) |
| num_enum_derive | 0.7.6 | BSD-3-Clause OR MIT OR Apache-2.0 | [上游](https://github.com/illicitonion/num_enum) |
| once_cell | 1.21.4 | MIT OR Apache-2.0 | [上游](https://github.com/matklad/once_cell) |
| open | 5.3.5 | MIT | [上游](https://github.com/Byron/open-rs) |
| openssl-src | 300.6.1+3.6.3 | MIT/Apache-2.0 | [上游](https://github.com/alexcrichton/openssl-src-rs) |
| openssl-sys | 0.9.116 | MIT | [上游](https://github.com/rust-openssl/rust-openssl) |
| option-ext | 0.2.0 | MPL-2.0 | [上游](https://github.com/soc/option-ext.git) |
| parking_lot | 0.12.5 | MIT OR Apache-2.0 | [上游](https://github.com/Amanieu/parking_lot) |
| parking_lot_core | 0.9.12 | MIT OR Apache-2.0 | [上游](https://github.com/Amanieu/parking_lot) |
| pathdiff | 0.2.3 | MIT/Apache-2.0 | [上游](https://github.com/Manishearth/pathdiff) |
| pbkdf2 | 0.13.0-rc.10 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/password-hashes) |
| percent-encoding | 2.3.2 | MIT OR Apache-2.0 | [上游](https://github.com/servo/rust-url/) |
| pin-project | 1.1.13 | Apache-2.0 OR MIT | [上游](https://github.com/taiki-e/pin-project) |
| pin-project-internal | 1.1.13 | Apache-2.0 OR MIT | [上游](https://github.com/taiki-e/pin-project) |
| pin-project-lite | 0.2.17 | Apache-2.0 OR MIT | [上游](https://github.com/taiki-e/pin-project-lite) |
| pkg-config | 0.3.33 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/pkg-config-rs) |
| polyval | 0.7.1 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/universal-hashes) |
| portable-atomic | 1.13.1 | Apache-2.0 OR MIT | [上游](https://github.com/taiki-e/portable-atomic) |
| potential_utf | 0.1.5 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| powerfmt | 0.2.0 | MIT OR Apache-2.0 | [上游](https://github.com/jhpratt/powerfmt) |
| ppv-lite86 | 0.2.21 | MIT OR Apache-2.0 | [上游](https://github.com/cryptocorrosion/cryptocorrosion) |
| proc-macro-crate | 3.5.0 | MIT OR Apache-2.0 | [上游](https://github.com/bkchr/proc-macro-crate) |
| proc-macro2 | 1.0.106 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/proc-macro2) |
| quanta | 0.12.6 | MIT | [上游](https://github.com/metrics-rs/quanta) |
| quick-xml | 0.37.5 | MIT | [上游](https://github.com/tafia/quick-xml) |
| quinn | 0.11.9 | MIT OR Apache-2.0 | [上游](https://github.com/quinn-rs/quinn) |
| quinn-proto | 0.11.14 | MIT OR Apache-2.0 | [上游](https://github.com/quinn-rs/quinn) |
| quinn-udp | 0.5.14 | MIT OR Apache-2.0 | [上游](https://github.com/quinn-rs/quinn) |
| quote | 1.0.45 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/quote) |
| radium | 0.7.0 | MIT | [上游](https://github.com/bitvecto-rs/radium) |
| rand | 0.8.6 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand) |
| rand | 0.9.4 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand) |
| rand_chacha | 0.3.1 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand) |
| rand_chacha | 0.9.0 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand) |
| rand_core | 0.10.1 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand_core) |
| rand_core | 0.6.4 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand) |
| rand_core | 0.9.5 | MIT OR Apache-2.0 | [上游](https://github.com/rust-random/rand) |
| ref-cast | 1.0.25 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/ref-cast) |
| ref-cast-impl | 1.0.25 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/ref-cast) |
| regex | 1.12.3 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/regex) |
| regex-automata | 0.4.14 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/regex) |
| regex-syntax | 0.8.10 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/regex) |
| reqwest | 0.12.28 | MIT OR Apache-2.0 | [上游](https://github.com/seanmonstar/reqwest) |
| ring | 0.17.14 | Apache-2.0 AND ISC | [上游](https://github.com/briansmith/ring) |
| rlimit | 0.10.2 | MIT | [上游](https://github.com/Nugine/rlimit/) |
| rustc-hash | 2.1.2 | Apache-2.0 OR MIT | [上游](https://github.com/rust-lang/rustc-hash) |
| rustix | 1.1.4 | Apache-2.0 WITH LLVM-exception OR Apache-2.0 OR MIT | [上游](https://github.com/bytecodealliance/rustix) |
| rustls | 0.23.40 | Apache-2.0 OR ISC OR MIT | [上游](https://github.com/rustls/rustls) |
| rustls-pki-types | 1.14.1 | MIT OR Apache-2.0 | [上游](https://github.com/rustls/pki-types) |
| rustls-webpki | 0.103.13 | ISC | [上游](https://github.com/rustls/webpki) |
| rustversion | 1.0.22 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/rustversion) |
| ryu | 1.0.23 | Apache-2.0 OR BSL-1.0 | [上游](https://github.com/dtolnay/ryu) |
| same-file | 1.0.6 | Unlicense/MIT | [上游](https://github.com/BurntSushi/same-file) |
| schemars | 0.9.0 | MIT | [上游](https://github.com/GREsau/schemars) |
| schemars | 1.2.1 | MIT | [上游](https://github.com/GREsau/schemars) |
| scopeguard | 1.2.0 | MIT OR Apache-2.0 | [上游](https://github.com/bluss/scopeguard) |
| serde | 1.0.228 | MIT OR Apache-2.0 | [上游](https://github.com/serde-rs/serde) |
| serde_core | 1.0.228 | MIT OR Apache-2.0 | [上游](https://github.com/serde-rs/serde) |
| serde_derive | 1.0.228 | MIT OR Apache-2.0 | [上游](https://github.com/serde-rs/serde) |
| serde_json | 1.0.150 | MIT OR Apache-2.0 | [上游](https://github.com/serde-rs/json) |
| serde_urlencoded | 0.7.1 | MIT/Apache-2.0 | [上游](https://github.com/nox/serde_urlencoded) |
| serde_with | 3.20.0 | MIT OR Apache-2.0 | [上游](https://github.com/jonasbb/serde_with/) |
| serde_with_macros | 3.20.0 | MIT OR Apache-2.0 | [上游](https://github.com/jonasbb/serde_with/) |
| sha1 | 0.11.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/hashes) |
| sha2 | 0.10.9 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/hashes) |
| sha2 | 0.11.0 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/hashes) |
| sharded-slab | 0.1.7 | MIT | [上游](https://github.com/hawkw/sharded-slab) |
| shlex | 2.0.1 | MIT OR Apache-2.0 | [上游](https://github.com/comex/rust-shlex) |
| signal-hook-registry | 1.4.8 | MIT OR Apache-2.0 | [上游](https://github.com/vorner/signal-hook) |
| simd-adler32 | 0.3.9 | MIT | [上游](https://github.com/mcountryman/simd-adler32) |
| size_format | 1.0.2 | MIT OR Apache-2.0 | [上游](https://github.com/aticu/size_format) |
| slab | 0.4.12 | MIT | [上游](https://github.com/tokio-rs/slab) |
| smallvec | 1.15.1 | MIT OR Apache-2.0 | [上游](https://github.com/servo/rust-smallvec) |
| smb2 | 0.11.2 | MIT OR Apache-2.0 | [上游](https://github.com/vdavid/smb2) |
| socket2 | 0.6.4 | MIT OR Apache-2.0 | [上游](https://github.com/rust-lang/socket2) |
| spinning_top | 0.3.0 | MIT/Apache-2.0 | [上游](https://github.com/rust-osdev/spinning_top) |
| ssh2 | 0.9.5 | MIT OR Apache-2.0 | [上游](https://github.com/alexcrichton/ssh2-rs) |
| stable_deref_trait | 1.2.1 | MIT OR Apache-2.0 | [上游](https://github.com/storyyeller/stable_deref_trait) |
| strsim | 0.11.1 | MIT | [上游](https://github.com/rapidfuzz/strsim-rs) |
| subtle | 2.6.1 | BSD-3-Clause | [上游](https://github.com/dalek-cryptography/subtle) |
| suppaftp | 11.0.0 | MIT OR Apache-2.0 | [上游](https://github.com/veeso/suppaftp) |
| syn | 2.0.117 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/syn) |
| sync_wrapper | 1.0.2 | Apache-2.0 | [上游](https://github.com/Actyx/sync_wrapper) |
| synstructure | 0.13.2 | MIT | [上游](https://github.com/mystor/synstructure) |
| tap | 1.0.1 | MIT | [上游](https://github.com/myrrlyn/tap) |
| tempfile | 3.27.0 | MIT OR Apache-2.0 | [上游](https://github.com/Stebalien/tempfile) |
| thiserror | 1.0.69 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/thiserror) |
| thiserror | 2.0.18 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/thiserror) |
| thiserror-impl | 1.0.69 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/thiserror) |
| thiserror-impl | 2.0.18 | MIT OR Apache-2.0 | [上游](https://github.com/dtolnay/thiserror) |
| thread_local | 1.1.10 | MIT OR Apache-2.0 | [上游](https://github.com/Amanieu/thread_local-rs) |
| time | 0.3.47 | MIT OR Apache-2.0 | [上游](https://github.com/time-rs/time) |
| time-core | 0.1.8 | MIT OR Apache-2.0 | [上游](https://github.com/time-rs/time) |
| time-macros | 0.2.27 | MIT OR Apache-2.0 | [上游](https://github.com/time-rs/time) |
| tinystr | 0.8.3 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| tinyvec | 1.11.0 | Zlib OR Apache-2.0 OR MIT | [上游](https://github.com/Lokathor/tinyvec) |
| tinyvec_macros | 0.1.1 | MIT OR Apache-2.0 OR Zlib | [上游](https://github.com/Soveu/tinyvec_macros) |
| tokio | 1.52.3 | MIT | [上游](https://github.com/tokio-rs/tokio) |
| tokio-macros | 2.7.0 | MIT | [上游](https://github.com/tokio-rs/tokio) |
| tokio-rustls | 0.26.4 | MIT OR Apache-2.0 | [上游](https://github.com/rustls/tokio-rustls) |
| tokio-socks | 0.5.3 | MIT | [上游](https://github.com/sticnarf/tokio-socks) |
| tokio-stream | 0.1.18 | MIT | [上游](https://github.com/tokio-rs/tokio) |
| tokio-util | 0.7.18 | MIT | [上游](https://github.com/tokio-rs/tokio) |
| toml_datetime | 1.1.1+spec-1.1.0 | MIT OR Apache-2.0 | [上游](https://github.com/toml-rs/toml) |
| toml_edit | 0.25.12+spec-1.1.0 | MIT OR Apache-2.0 | [上游](https://github.com/toml-rs/toml) |
| toml_parser | 1.1.2+spec-1.1.0 | MIT OR Apache-2.0 | [上游](https://github.com/toml-rs/toml) |
| tower | 0.5.3 | MIT | [上游](https://github.com/tower-rs/tower) |
| tower-http | 0.6.11 | MIT | [上游](https://github.com/tower-rs/tower-http) |
| tower-layer | 0.3.3 | MIT | [上游](https://github.com/tower-rs/tower) |
| tower-service | 0.3.3 | MIT | [上游](https://github.com/tower-rs/tower) |
| tracing | 0.1.44 | MIT | [上游](https://github.com/tokio-rs/tracing) |
| tracing-attributes | 0.1.31 | MIT | [上游](https://github.com/tokio-rs/tracing) |
| tracing-core | 0.1.36 | MIT | [上游](https://github.com/tokio-rs/tracing) |
| tracing-subscriber | 0.3.23 | MIT | [上游](https://github.com/tokio-rs/tracing) |
| try-lock | 0.2.5 | MIT | [上游](https://github.com/seanmonstar/try-lock) |
| twox-hash | 2.1.2 | MIT | [上游](https://github.com/shepmaster/twox-hash) |
| typenum | 1.20.1 | MIT OR Apache-2.0 | [上游](https://github.com/paholg/typenum) |
| typewit | 1.15.2 | Zlib | [上游](https://github.com/rodrimati1992/typewit/) |
| unicase | 2.9.0 | MIT OR Apache-2.0 | [上游](https://github.com/seanmonstar/unicase) |
| unicode-ident | 1.0.24 | (MIT OR Apache-2.0) AND Unicode-3.0 | [上游](https://github.com/dtolnay/unicode-ident) |
| universal-hash | 0.6.1 | MIT OR Apache-2.0 | [上游](https://github.com/RustCrypto/traits) |
| untrusted | 0.7.1 | ISC | [上游](https://github.com/briansmith/untrusted) |
| untrusted | 0.9.0 | ISC | [上游](https://github.com/briansmith/untrusted) |
| unty | 0.0.4 | MIT OR Apache-2.0 | [上游](https://github.com/bincode-org/unty) |
| url | 2.5.8 | MIT OR Apache-2.0 | [上游](https://github.com/servo/rust-url) |
| urlencoding | 2.1.3 | MIT | [上游](https://github.com/kornelski/rust_urlencoding) |
| utf8_iter | 1.0.4 | Apache-2.0 OR MIT | [上游](https://github.com/hsivonen/utf8_iter) |
| uuid | 1.23.2 | Apache-2.0 OR MIT | [上游](https://github.com/uuid-rs/uuid) |
| vcpkg | 0.2.15 | MIT/Apache-2.0 | [上游](https://github.com/mcgoo/vcpkg-rs) |
| version_check | 0.9.5 | MIT/Apache-2.0 | [上游](https://github.com/SergioBenitez/version_check) |
| virtue | 0.0.18 | MIT | [上游](https://github.com/bincode-org/virtue) |
| walkdir | 2.5.0 | Unlicense/MIT | [上游](https://github.com/BurntSushi/walkdir) |
| want | 0.3.1 | MIT | [上游](https://github.com/seanmonstar/want) |
| web-time | 1.1.0 | MIT OR Apache-2.0 | [上游](https://github.com/daxpedda/web-time) |
| webpki-roots | 1.0.7 | CDLA-Permissive-2.0 | [上游](https://github.com/rustls/webpki-roots) |
| winnow | 1.0.3 | MIT | [上游](https://github.com/winnow-rs/winnow) |
| writeable | 0.6.3 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| wyz | 0.5.1 | MIT | [上游](https://github.com/myrrlyn/wyz) |
| yoke | 0.8.2 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| yoke-derive | 0.8.2 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| zerocopy | 0.8.50 | BSD-2-Clause OR Apache-2.0 OR MIT | [上游](https://github.com/google/zerocopy) |
| zerofrom | 0.1.8 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| zerofrom-derive | 0.1.7 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| zeroize | 1.8.2 | Apache-2.0 OR MIT | [上游](https://github.com/RustCrypto/utils) |
| zerotrie | 0.2.4 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| zerovec | 0.11.6 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| zerovec-derive | 0.11.3 | Unicode-3.0 | [上游](https://github.com/unicode-org/icu4x) |
| zmij | 1.0.21 | MIT | [上游](https://github.com/dtolnay/zmij) |

## Android

| 依赖 | 许可（POM） |
| --- | --- |
| [androidx.activity:activity:1.9.3](https://dl.google.com/dl/android/maven2/androidx/activity/activity/1.9.3/activity-1.9.3.pom) | POM 未声明，查看上游条款 |
| [androidx.activity:activity-compose:1.9.3](https://dl.google.com/dl/android/maven2/androidx/activity/activity-compose/1.9.3/activity-compose-1.9.3.pom) | POM 未声明，查看上游条款 |
| [androidx.activity:activity-ktx:1.9.3](https://dl.google.com/dl/android/maven2/androidx/activity/activity-ktx/1.9.3/activity-ktx-1.9.3.pom) | POM 未声明，查看上游条款 |
| [androidx.annotation:annotation:1.8.1](https://dl.google.com/dl/android/maven2/androidx/annotation/annotation/1.8.1/annotation-1.8.1.pom) | POM 未声明，查看上游条款 |
| [androidx.annotation:annotation-experimental:1.4.1](https://dl.google.com/dl/android/maven2/androidx/annotation/annotation-experimental/1.4.1/annotation-experimental-1.4.1.pom) | POM 未声明，查看上游条款 |
| [androidx.annotation:annotation-jvm:1.8.1](https://dl.google.com/dl/android/maven2/androidx/annotation/annotation-jvm/1.8.1/annotation-jvm-1.8.1.pom) | POM 未声明，查看上游条款 |
| [androidx.appcompat:appcompat:1.6.1](https://dl.google.com/dl/android/maven2/androidx/appcompat/appcompat/1.6.1/appcompat-1.6.1.pom) | POM 未声明，查看上游条款 |
| [androidx.appcompat:appcompat-resources:1.6.1](https://dl.google.com/dl/android/maven2/androidx/appcompat/appcompat-resources/1.6.1/appcompat-resources-1.6.1.pom) | POM 未声明，查看上游条款 |
| [androidx.arch.core:core-common:2.2.0](https://dl.google.com/dl/android/maven2/androidx/arch/core/core-common/2.2.0/core-common-2.2.0.pom) | POM 未声明，查看上游条款 |
| [androidx.arch.core:core-runtime:2.2.0](https://dl.google.com/dl/android/maven2/androidx/arch/core/core-runtime/2.2.0/core-runtime-2.2.0.pom) | POM 未声明，查看上游条款 |
| [androidx.autofill:autofill:1.0.0](https://dl.google.com/dl/android/maven2/androidx/autofill/autofill/1.0.0/autofill-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.camera.featurecombinationquery:featurecombinationquery:1.5.3](https://dl.google.com/dl/android/maven2/androidx/camera/featurecombinationquery/featurecombinationquery/1.5.3/featurecombinationquery-1.5.3.pom) | POM 未声明，查看上游条款 |
| [androidx.camera:camera-camera2:1.5.3](https://dl.google.com/dl/android/maven2/androidx/camera/camera-camera2/1.5.3/camera-camera2-1.5.3.pom) | POM 未声明，查看上游条款 |
| [androidx.camera:camera-core:1.5.3](https://dl.google.com/dl/android/maven2/androidx/camera/camera-core/1.5.3/camera-core-1.5.3.pom) | POM 未声明，查看上游条款 |
| [androidx.camera:camera-lifecycle:1.5.3](https://dl.google.com/dl/android/maven2/androidx/camera/camera-lifecycle/1.5.3/camera-lifecycle-1.5.3.pom) | POM 未声明，查看上游条款 |
| [androidx.camera:camera-video:1.5.3](https://dl.google.com/dl/android/maven2/androidx/camera/camera-video/1.5.3/camera-video-1.5.3.pom) | POM 未声明，查看上游条款 |
| [androidx.camera:camera-view:1.5.3](https://dl.google.com/dl/android/maven2/androidx/camera/camera-view/1.5.3/camera-view-1.5.3.pom) | POM 未声明，查看上游条款 |
| [androidx.collection:collection:1.4.4](https://dl.google.com/dl/android/maven2/androidx/collection/collection/1.4.4/collection-1.4.4.pom) | POM 未声明，查看上游条款 |
| [androidx.collection:collection-jvm:1.4.4](https://dl.google.com/dl/android/maven2/androidx/collection/collection-jvm/1.4.4/collection-jvm-1.4.4.pom) | POM 未声明，查看上游条款 |
| [androidx.collection:collection-ktx:1.4.4](https://dl.google.com/dl/android/maven2/androidx/collection/collection-ktx/1.4.4/collection-ktx-1.4.4.pom) | POM 未声明，查看上游条款 |
| [androidx.compose.animation:animation:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/animation/animation/1.7.5/animation-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.animation:animation-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/animation/animation-android/1.7.5/animation-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.animation:animation-core:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/animation/animation-core/1.7.5/animation-core-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.animation:animation-core-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/animation/animation-core-android/1.7.5/animation-core-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.foundation:foundation:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/foundation/foundation/1.7.5/foundation-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.foundation:foundation-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/foundation/foundation-android/1.7.5/foundation-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.foundation:foundation-layout:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/foundation/foundation-layout/1.7.5/foundation-layout-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.foundation:foundation-layout-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/foundation/foundation-layout-android/1.7.5/foundation-layout-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material3:material3:1.3.1](https://dl.google.com/dl/android/maven2/androidx/compose/material3/material3/1.3.1/material3-1.3.1.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material3:material3-android:1.3.1](https://dl.google.com/dl/android/maven2/androidx/compose/material3/material3-android/1.3.1/material3-android-1.3.1.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material:material-icons-core:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/material/material-icons-core/1.7.5/material-icons-core-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material:material-icons-core-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/material/material-icons-core-android/1.7.5/material-icons-core-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material:material-icons-extended:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/material/material-icons-extended/1.7.5/material-icons-extended-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material:material-icons-extended-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/material/material-icons-extended-android/1.7.5/material-icons-extended-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.material:material-ripple:1.7.0](https://dl.google.com/dl/android/maven2/androidx/compose/material/material-ripple/1.7.0/material-ripple-1.7.0.pom) | POM 未声明，查看上游条款 |
| [androidx.compose.material:material-ripple-android:1.7.0](https://dl.google.com/dl/android/maven2/androidx/compose/material/material-ripple-android/1.7.0/material-ripple-android-1.7.0.pom) | POM 未声明，查看上游条款 |
| [androidx.compose.runtime:runtime:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/runtime/runtime/1.7.5/runtime-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.runtime:runtime-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/runtime/runtime-android/1.7.5/runtime-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.runtime:runtime-saveable:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/runtime/runtime-saveable/1.7.5/runtime-saveable-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.runtime:runtime-saveable-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/runtime/runtime-saveable-android/1.7.5/runtime-saveable-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui/1.7.5/ui-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-android/1.7.5/ui-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-geometry:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-geometry/1.7.5/ui-geometry-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-geometry-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-geometry-android/1.7.5/ui-geometry-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-graphics:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-graphics/1.7.5/ui-graphics-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-graphics-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-graphics-android/1.7.5/ui-graphics-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-text:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-text/1.7.5/ui-text-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-text-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-text-android/1.7.5/ui-text-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-tooling-preview:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-tooling-preview/1.7.5/ui-tooling-preview-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-tooling-preview-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-tooling-preview-android/1.7.5/ui-tooling-preview-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-unit:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-unit/1.7.5/ui-unit-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-unit-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-unit-android/1.7.5/ui-unit-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-util:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-util/1.7.5/ui-util-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.compose.ui:ui-util-android:1.7.5](https://dl.google.com/dl/android/maven2/androidx/compose/ui/ui-util-android/1.7.5/ui-util-android-1.7.5.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.concurrent:concurrent-futures:1.1.0](https://dl.google.com/dl/android/maven2/androidx/concurrent/concurrent-futures/1.1.0/concurrent-futures-1.1.0.pom) | POM 未声明，查看上游条款 |
| [androidx.concurrent:concurrent-futures-ktx:1.1.0](https://dl.google.com/dl/android/maven2/androidx/concurrent/concurrent-futures-ktx/1.1.0/concurrent-futures-ktx-1.1.0.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [androidx.core:core:1.16.0](https://dl.google.com/dl/android/maven2/androidx/core/core/1.16.0/core-1.16.0.pom) | POM 未声明，查看上游条款 |
| [androidx.core:core-ktx:1.16.0](https://dl.google.com/dl/android/maven2/androidx/core/core-ktx/1.16.0/core-ktx-1.16.0.pom) | POM 未声明，查看上游条款 |
| [androidx.core:core-viewtree:1.0.0](https://dl.google.com/dl/android/maven2/androidx/core/core-viewtree/1.0.0/core-viewtree-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.cursoradapter:cursoradapter:1.0.0](https://dl.google.com/dl/android/maven2/androidx/cursoradapter/cursoradapter/1.0.0/cursoradapter-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.customview:customview:1.0.0](https://dl.google.com/dl/android/maven2/androidx/customview/customview/1.0.0/customview-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.customview:customview-poolingcontainer:1.0.0](https://dl.google.com/dl/android/maven2/androidx/customview/customview-poolingcontainer/1.0.0/customview-poolingcontainer-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.documentfile:documentfile:1.0.1](https://dl.google.com/dl/android/maven2/androidx/documentfile/documentfile/1.0.1/documentfile-1.0.1.pom) | POM 未声明，查看上游条款 |
| [androidx.drawerlayout:drawerlayout:1.0.0](https://dl.google.com/dl/android/maven2/androidx/drawerlayout/drawerlayout/1.0.0/drawerlayout-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.emoji2:emoji2:1.3.0](https://dl.google.com/dl/android/maven2/androidx/emoji2/emoji2/1.3.0/emoji2-1.3.0.pom) | POM 未声明，查看上游条款 |
| [androidx.emoji2:emoji2-views-helper:1.3.0](https://dl.google.com/dl/android/maven2/androidx/emoji2/emoji2-views-helper/1.3.0/emoji2-views-helper-1.3.0.pom) | POM 未声明，查看上游条款 |
| [androidx.exifinterface:exifinterface:1.4.2](https://dl.google.com/dl/android/maven2/androidx/exifinterface/exifinterface/1.4.2/exifinterface-1.4.2.pom) | POM 未声明，查看上游条款 |
| [androidx.fragment:fragment:1.3.6](https://dl.google.com/dl/android/maven2/androidx/fragment/fragment/1.3.6/fragment-1.3.6.pom) | POM 未声明，查看上游条款 |
| [androidx.graphics:graphics-path:1.0.1](https://dl.google.com/dl/android/maven2/androidx/graphics/graphics-path/1.0.1/graphics-path-1.0.1.pom) | POM 未声明，查看上游条款 |
| [androidx.interpolator:interpolator:1.0.0](https://dl.google.com/dl/android/maven2/androidx/interpolator/interpolator/1.0.0/interpolator-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-common:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-common/2.8.7/lifecycle-common-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-common-java8:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-common-java8/2.8.7/lifecycle-common-java8-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-common-jvm:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-common-jvm/2.8.7/lifecycle-common-jvm-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-livedata:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-livedata/2.8.7/lifecycle-livedata-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-livedata-core:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-livedata-core/2.8.7/lifecycle-livedata-core-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-livedata-core-ktx:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-livedata-core-ktx/2.8.7/lifecycle-livedata-core-ktx-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-process:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-process/2.8.7/lifecycle-process-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-runtime:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-runtime/2.8.7/lifecycle-runtime-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-runtime-android:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-runtime-android/2.8.7/lifecycle-runtime-android-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-runtime-compose:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-runtime-compose/2.8.7/lifecycle-runtime-compose-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-runtime-compose-android:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-runtime-compose-android/2.8.7/lifecycle-runtime-compose-android-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-runtime-ktx:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-runtime-ktx/2.8.7/lifecycle-runtime-ktx-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-runtime-ktx-android:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-runtime-ktx-android/2.8.7/lifecycle-runtime-ktx-android-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-viewmodel:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-viewmodel/2.8.7/lifecycle-viewmodel-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-viewmodel-android:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-viewmodel-android/2.8.7/lifecycle-viewmodel-android-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-viewmodel-compose/2.8.7/lifecycle-viewmodel-compose-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-viewmodel-compose-android:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-viewmodel-compose-android/2.8.7/lifecycle-viewmodel-compose-android-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-viewmodel-ktx/2.8.7/lifecycle-viewmodel-ktx-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.lifecycle:lifecycle-viewmodel-savedstate:2.8.7](https://dl.google.com/dl/android/maven2/androidx/lifecycle/lifecycle-viewmodel-savedstate/2.8.7/lifecycle-viewmodel-savedstate-2.8.7.pom) | POM 未声明，查看上游条款 |
| [androidx.loader:loader:1.0.0](https://dl.google.com/dl/android/maven2/androidx/loader/loader/1.0.0/loader-1.0.0.pom) | POM 未声明，查看上游条款 |
| [androidx.profileinstaller:profileinstaller:1.3.1](https://dl.google.com/dl/android/maven2/androidx/profileinstaller/profileinstaller/1.3.1/profileinstaller-1.3.1.pom) | POM 未声明，查看上游条款 |
| [androidx.resourceinspection:resourceinspection-annotation:1.0.1](https://dl.google.com/dl/android/maven2/androidx/resourceinspection/resourceinspection-annotation/1.0.1/resourceinspection-annotation-1.0.1.pom) | POM 未声明，查看上游条款 |
| [androidx.savedstate:savedstate:1.2.1](https://dl.google.com/dl/android/maven2/androidx/savedstate/savedstate/1.2.1/savedstate-1.2.1.pom) | POM 未声明，查看上游条款 |
| [androidx.savedstate:savedstate-ktx:1.2.1](https://dl.google.com/dl/android/maven2/androidx/savedstate/savedstate-ktx/1.2.1/savedstate-ktx-1.2.1.pom) | POM 未声明，查看上游条款 |
| [androidx.startup:startup-runtime:1.1.1](https://dl.google.com/dl/android/maven2/androidx/startup/startup-runtime/1.1.1/startup-runtime-1.1.1.pom) | POM 未声明，查看上游条款 |
| [androidx.tracing:tracing:1.2.0](https://dl.google.com/dl/android/maven2/androidx/tracing/tracing/1.2.0/tracing-1.2.0.pom) | POM 未声明，查看上游条款 |
| [androidx.tracing:tracing-ktx:1.2.0](https://dl.google.com/dl/android/maven2/androidx/tracing/tracing-ktx/1.2.0/tracing-ktx-1.2.0.pom) | POM 未声明，查看上游条款 |
| [androidx.vectordrawable:vectordrawable:1.1.0](https://dl.google.com/dl/android/maven2/androidx/vectordrawable/vectordrawable/1.1.0/vectordrawable-1.1.0.pom) | POM 未声明，查看上游条款 |
| [androidx.vectordrawable:vectordrawable-animated:1.1.0](https://dl.google.com/dl/android/maven2/androidx/vectordrawable/vectordrawable-animated/1.1.0/vectordrawable-animated-1.1.0.pom) | POM 未声明，查看上游条款 |
| [androidx.versionedparcelable:versionedparcelable:1.1.1](https://dl.google.com/dl/android/maven2/androidx/versionedparcelable/versionedparcelable/1.1.1/versionedparcelable-1.1.1.pom) | POM 未声明，查看上游条款 |
| [androidx.viewpager:viewpager:1.0.0](https://dl.google.com/dl/android/maven2/androidx/viewpager/viewpager/1.0.0/viewpager-1.0.0.pom) | POM 未声明，查看上游条款 |
| [com.google.android.datatransport:transport-api:2.2.1](https://dl.google.com/dl/android/maven2/com/google/android/datatransport/transport-api/2.2.1/transport-api-2.2.1.pom) | POM 未声明，查看上游条款 |
| [com.google.android.datatransport:transport-backend-cct:2.3.3](https://dl.google.com/dl/android/maven2/com/google/android/datatransport/transport-backend-cct/2.3.3/transport-backend-cct-2.3.3.pom) | POM 未声明，查看上游条款 |
| [com.google.android.datatransport:transport-runtime:2.2.6](https://dl.google.com/dl/android/maven2/com/google/android/datatransport/transport-runtime/2.2.6/transport-runtime-2.2.6.pom) | POM 未声明，查看上游条款 |
| [com.google.android.gms:play-services-base:18.5.0](https://dl.google.com/dl/android/maven2/com/google/android/gms/play-services-base/18.5.0/play-services-base-18.5.0.pom) | POM 未声明，查看上游条款 |
| [com.google.android.gms:play-services-basement:18.4.0](https://dl.google.com/dl/android/maven2/com/google/android/gms/play-services-basement/18.4.0/play-services-basement-18.4.0.pom) | POM 未声明，查看上游条款 |
| [com.google.android.gms:play-services-mlkit-barcode-scanning:18.3.1](https://dl.google.com/dl/android/maven2/com/google/android/gms/play-services-mlkit-barcode-scanning/18.3.1/play-services-mlkit-barcode-scanning-18.3.1.pom) | POM 未声明，查看上游条款 |
| [com.google.android.gms:play-services-tasks:18.2.0](https://dl.google.com/dl/android/maven2/com/google/android/gms/play-services-tasks/18.2.0/play-services-tasks-18.2.0.pom) | POM 未声明，查看上游条款 |
| [com.google.android.odml:image:1.0.0-beta1](https://dl.google.com/dl/android/maven2/com/google/android/odml/image/1.0.0-beta1/image-1.0.0-beta1.pom) | POM 未声明，查看上游条款 |
| [com.google.auto.value:auto-value-annotations:1.6.3](https://repo.maven.apache.org/maven2/com/google/auto/value/auto-value-annotations/1.6.3/auto-value-annotations-1.6.3.pom) | POM 未声明，查看上游条款 |
| [com.google.firebase:firebase-annotations:16.0.0](https://repo.maven.apache.org/maven2/com/google/firebase/firebase-annotations/16.0.0/firebase-annotations-16.0.0.pom) | POM 未声明，查看上游条款 |
| [com.google.firebase:firebase-components:16.1.0](https://repo.maven.apache.org/maven2/com/google/firebase/firebase-components/16.1.0/firebase-components-16.1.0.pom) | POM 未声明，查看上游条款 |
| [com.google.firebase:firebase-encoders:16.1.0](https://repo.maven.apache.org/maven2/com/google/firebase/firebase-encoders/16.1.0/firebase-encoders-16.1.0.pom) | POM 未声明，查看上游条款 |
| [com.google.firebase:firebase-encoders-json:17.1.0](https://repo.maven.apache.org/maven2/com/google/firebase/firebase-encoders-json/17.1.0/firebase-encoders-json-17.1.0.pom) | POM 未声明，查看上游条款 |
| [com.google.guava:listenablefuture:1.0](https://repo.maven.apache.org/maven2/com/google/guava/listenablefuture/1.0/listenablefuture-1.0.pom) | POM 未声明，查看上游条款 |
| [com.google.mlkit:barcode-scanning:17.3.0](https://dl.google.com/dl/android/maven2/com/google/mlkit/barcode-scanning/17.3.0/barcode-scanning-17.3.0.pom) | POM 未声明，查看上游条款 |
| [com.google.mlkit:barcode-scanning-common:17.0.0](https://dl.google.com/dl/android/maven2/com/google/mlkit/barcode-scanning-common/17.0.0/barcode-scanning-common-17.0.0.pom) | POM 未声明，查看上游条款 |
| [com.google.mlkit:common:18.11.0](https://dl.google.com/dl/android/maven2/com/google/mlkit/common/18.11.0/common-18.11.0.pom) | POM 未声明，查看上游条款 |
| [com.google.mlkit:vision-common:17.3.0](https://dl.google.com/dl/android/maven2/com/google/mlkit/vision-common/17.3.0/vision-common-17.3.0.pom) | POM 未声明，查看上游条款 |
| [com.google.mlkit:vision-interfaces:16.3.0](https://dl.google.com/dl/android/maven2/com/google/mlkit/vision-interfaces/16.3.0/vision-interfaces-16.3.0.pom) | POM 未声明，查看上游条款 |
| [javax.inject:javax.inject:1](https://repo.maven.apache.org/maven2/javax/inject/javax.inject/1/javax.inject-1.pom) | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| [org.jetbrains.kotlin:kotlin-stdlib:2.2.20](https://repo.maven.apache.org/maven2/org/jetbrains/kotlin/kotlin-stdlib/2.2.20/kotlin-stdlib-2.2.20.pom) | POM 未声明，查看上游条款 |
| [org.jetbrains.kotlin:kotlin-stdlib-common:2.2.20](https://repo.maven.apache.org/maven2/org/jetbrains/kotlin/kotlin-stdlib-common/2.2.20/kotlin-stdlib-common-2.2.20.pom) | POM 未声明，查看上游条款 |
| [org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-android/1.8.1/kotlinx-coroutines-android-1.8.1.pom) | POM 未声明，查看上游条款 |
| [org.jetbrains.kotlinx:kotlinx-coroutines-bom:1.8.1](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-bom/1.8.1/kotlinx-coroutines-bom-1.8.1.pom) | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| [org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-core/1.8.1/kotlinx-coroutines-core-1.8.1.pom) | POM 未声明，查看上游条款 |
| [org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.8.1](https://repo.maven.apache.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-core-jvm/1.8.1/kotlinx-coroutines-core-jvm-1.8.1.pom) | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| [org.jetbrains:annotations:23.0.0](https://repo.maven.apache.org/maven2/org/jetbrains/annotations/23.0.0/annotations-23.0.0.pom) | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| [org.jspecify:jspecify:1.0.0](https://repo.maven.apache.org/maven2/org/jspecify/jspecify/1.0.0/jspecify-1.0.0.pom) | [The Apache License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
