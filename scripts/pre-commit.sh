#!/usr/bin/env bash
set -euo pipefail

# Simple pre-commit secret scan (POSIX)
patterns=(
  "password"
  "pass\\b"
  "pwd\\b"
  "secret"
  "api[_-]?key"
  "apikey"
  "token"
  "access[_-]?key"
  "aws_access_key_id"
  "aws_secret_access_key"
  "BEGIN RSA PRIVATE KEY"
  "BEGIN PRIVATE KEY"
  "client_secret"
  "db_password"
  "Authorization:"
  "Bearer "
)

found=0
for p in "${patterns[@]}"; do
  if grep -RInE --exclude-dir=.git --binary-files=without-match "$p" . >/dev/null 2>&1; then
    echo "Possible secret pattern detected: $p"
    grep -RInE --exclude-dir=.git --binary-files=without-match "$p" . || true
    found=1
  fi
done

if [ "$found" -eq 1 ]; then
  echo "Secrets detected — aborting commit." >&2
  exit 1
else
  echo "No obvious secrets found."
  exit 0
fi
