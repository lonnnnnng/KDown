#!/usr/bin/env python3
"""作者: long；单独生成首发签名，拒绝覆盖既有证书，密码不进入命令参数或输出。"""
import argparse
import os
from pathlib import Path
import secrets
import subprocess


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--directory", required=True, type=Path)
    args = parser.parse_args()
    directory = args.directory.expanduser().resolve()
    # 作者: long；签名丢失会破坏后续覆盖升级，因此只接受新目录，不能重置已发布的身份。
    directory.mkdir(mode=0o700, parents=True, exist_ok=False)
    password = secrets.token_hex(32)
    store = directory / "kdown-release.p12"
    env = dict(os.environ, KDOWN_GENERATED_PASSWORD=password)
    subprocess.run([
        "keytool", "-genkeypair", "-keystore", str(store), "-storetype", "PKCS12",
        "-alias", "kdown-release", "-keyalg", "RSA", "-keysize", "4096", "-sigalg", "SHA256withRSA",
        "-validity", "10000", "-dname", "CN=KDown, OU=Android, O=long, C=CN",
        "-storepass:env", "KDOWN_GENERATED_PASSWORD", "-keypass:env", "KDOWN_GENERATED_PASSWORD",
    ], env=env, check=True)
    store.chmod(0o600)
    config = directory / "key.properties"
    with config.open("x") as stream:
        stream.write(f"storeFile={store}\nstorePassword={password}\nkeyAlias=kdown-release\nkeyPassword={password}\n")
    config.chmod(0o600)
    subprocess.run(["keytool", "-exportcert", "-keystore", str(store), "-alias", "kdown-release",
        "-storepass:env", "KDOWN_GENERATED_PASSWORD", "-file", str(directory / "release-certificate.der")], env=env, check=True)
    print(f"KDown signing created: {directory}")
    print("Keep the entire directory in a private backup; never commit it.")


if __name__ == "__main__":
    main()
