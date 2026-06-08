#!/usr/bin/env bash
set -euo pipefail

HOOK_PATH=".git/hooks/pre-commit"
cat > "$HOOK_PATH" <<'HOOK'
#!/usr/bin/env bash
# Cross-platform pre-commit hook: prefer bash script, fallback to PowerShell
if [ -x "$(command -v bash)" ] && [ -f "scripts/pre-commit.sh" ]; then
  bash scripts/pre-commit.sh || exit $?
elif command -v pwsh >/dev/null 2>&1 && [ -f "scripts/pre-commit.ps1" ]; then
  pwsh -NoProfile -ExecutionPolicy Bypass -File "scripts/pre-commit.ps1" || exit $?
else
  echo "No pre-commit scanner available." >&2
fi
HOOK

chmod +x "$HOOK_PATH"
echo "Installed pre-commit hook at $HOOK_PATH"
