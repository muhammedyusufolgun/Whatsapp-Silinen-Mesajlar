#!/usr/bin/env bash
set -euo pipefail
umask 077
repo='muhammedyusufolgun/Whatsapp-Silinen-Mesajlar'
command -v keytool >/dev/null || { echo 'Java JDK gerekli'; exit 1; }
command -v gh >/dev/null || { echo 'GitHub CLI gerekli'; exit 1; }
gh auth status || gh auth login --web
dir="$HOME/.olgun-signing"
mkdir -p "$dir"
key="$dir/olgun-release.jks"
if [ ! -f "$key" ]; then
  keytool -genkeypair -storetype PKCS12 -keystore "$key" -alias olgun -keyalg RSA -keysize 4096 -validity 10950
fi
keytool -list -keystore "$key" -alias olgun >/dev/null
read -rsp 'Anahtar deposu parolası: ' pass
echo
trap 'unset pass' EXIT
base64 -w0 "$key" | gh secret set RELEASE_KEYSTORE_BASE64 --repo "$repo"
printf '%s' "$pass" | gh secret set RELEASE_STORE_PASSWORD --repo "$repo"
printf '%s' "$pass" | gh secret set RELEASE_KEY_PASSWORD --repo "$repo"
printf '%s' olgun | gh secret set RELEASE_KEY_ALIAS --repo "$repo"
gh workflow run build.yml --repo "$repo" --ref main
echo 'Anahtar dosyanızı güvenli biçimde yedekleyin:'
echo "$key"
echo 'Play Protect onayı ayrıca gereklidir.'
