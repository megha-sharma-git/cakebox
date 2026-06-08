# Cakebox — UI test project

## Overview

This repository contains a simple Java project (Maven) with a small Selenium / Cucumber test suite that automates browsing the Cakebox website.

Key points:
- Java 17, Maven build
- Tests use Cucumber and Selenium
- `WebDriverManager` is used to manage ChromeDriver automatically in tests

## Prerequisites

- Java 17 (or compatible JDK)
- Maven
- Internet access for `WebDriverManager` to download browser drivers on first run

## Build & Run Tests

From the repository root run:

```bash
mvn test
```

This executes the Cucumber tests defined under `src/test/Feature` and the step implementations in `src/test/java/Steps`.

## WebDriver / ChromeDriver

The project uses `io.github.bonigarcia:webdrivermanager` to resolve and download the correct ChromeDriver binary at runtime. You do not need to commit or provide a local driver binary. If you need to override this behavior (e.g., offline environment), set the `CHROME_DRIVER_PATH` environment variable before running tests.

Example (PowerShell):

```powershell
$env:CHROME_DRIVER_PATH = 'C:\path\to\chromedriver.exe'
mvn test
```

## Pre-commit secret scan

I added a simple PowerShell pre-commit scanner at `scripts/pre-commit.ps1` that checks for common secret patterns and returns non-zero if it finds suspicious matches. To install a Git hook that runs it (Windows / PowerShell):

```powershell
# from repo root
Set-Content -Path .git\hooks\pre-commit -Value 'pwsh -NoProfile -ExecutionPolicy Bypass -File "$PWD\\scripts\\pre-commit.ps1"' -Force
pwsh -NoProfile -Command "Set-ExecutionPolicy -Scope CurrentUser -ExecutionPolicy RemoteSigned -Force"
```

Tweak the script (`scripts/pre-commit.ps1`) if it generates false positives for your environment.

## Files changed / added

- Updated `.gitignore` to include `.idea/` so IDE metadata is not committed.
- Updated `src/test/java/Steps/StepToReproduce.java` to use `WebDriverManager.chromedriver().setup()` instead of a hard-coded local path.
- Added `io.github.bonigarcia:webdrivermanager` dependency to `pom.xml` (test scope).
- Added `scripts/pre-commit.ps1` (PowerShell secret scanner).

## Secrets & Sensitive Data Guidance

- Do not commit credentials, private keys, or environment-specific secrets. Use environment variables or CI secret stores (GitHub Actions secrets, Vault, etc.).
- If you previously committed sensitive files, remove them from Git history using tools like `git filter-repo` or the BFG Repo Cleaner, then rotate the exposed secrets.

## Notes

- The test suite currently contains a step implementation that navigates and interacts with the Cakebox website. Some steps are placeholders and marked pending.
- If you want, I can: remove `.idea/` from the repository history, add a pre-commit Git hook installer script (cross-platform), or add a `README` section on contributing and test expectations.

---
Generated on 2026-06-08 by repository maintenance tooling.
