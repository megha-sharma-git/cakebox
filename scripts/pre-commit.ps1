# Pre-commit secret scan script (PowerShell)
# Run this before committing. Returns non-zero if potential secrets found.

$patterns = @(
    "password",
    "pass\b",
    "pwd\b",
    "secret",
    "api[_-]?key",
    "apikey",
    "token",
    "access[_-]?key",
    "aws_access_key_id",
    "aws_secret_access_key",
    "BEGIN RSA PRIVATE KEY",
    "BEGIN PRIVATE KEY",
    "client_secret",
    "db_password",
    "Authorization:",
    "Bearer "
)

$found = $false
Get-ChildItem -Recurse -File -ErrorAction SilentlyContinue | Where-Object { $_.FullName -notmatch "\\.git\\" } | ForEach-Object {
    try {
        $text = Get-Content -Raw -ErrorAction Stop $_.FullName
        foreach ($p in $patterns) {
            if ($text -match $p) {
                Write-Host "Possible secret found in $($_.FullName): $p"
                $found = $true
            }
        }
    } catch {
        # ignore binary/unreadable files
    }
}

if ($found) {
    Write-Host "Secrets detected — aborting commit." -ForegroundColor Red
    exit 1
} else {
    Write-Host "No obvious secrets found." -ForegroundColor Green
    exit 0
}
