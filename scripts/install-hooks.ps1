# PowerShell installer for pre-commit hook
$hookPath = ".git\hooks\pre-commit"
$hookContent = @'
#!/usr/bin/env bash
if [ -f "scripts/pre-commit.sh" ]; then
  bash scripts/pre-commit.sh
elif command -v pwsh >/dev/null 2>&1; then
  pwsh -NoProfile -ExecutionPolicy Bypass -File "$PWD\scripts\pre-commit.ps1"
else
  echo "No pre-commit scanner available." >&2
fi
'@

Set-Content -Path $hookPath -Value $hookContent -Force
Write-Host "Installed pre-commit hook at $hookPath"
