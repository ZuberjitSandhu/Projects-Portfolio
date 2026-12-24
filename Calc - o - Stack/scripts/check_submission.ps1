Param()

$ErrorActionPreference = "Stop"

if ($args.Count -ne 0) {
    Write-Host "Usage: powershell -ExecutionPolicy Bypass -File scripts\check_submission.ps1"
    exit 2
}

$RootDir = Resolve-Path (Join-Path $PSScriptRoot "..")
$TestFile = Join-Path $RootDir "src\test\java\CalculatorTest.java"
if (-not (Test-Path $TestFile -PathType Leaf)) {
    Write-Error "READINESS CHECK FAILED: missing src/test/java/CalculatorTest.java."
    exit 1
}

$TestText = [System.IO.File]::ReadAllText($TestFile)
$TestCount = [regex]::Matches($TestText, "(?m)^\s*@Test\b").Count
Write-Host "CalculatorTest @Test method count: $TestCount"
if ($TestCount -lt 5) {
    Write-Error "READINESS CHECK FAILED: add at least 5 meaningful @Test methods."
    exit 1
}

Write-Host "Running all instructor-provided public tests..."
$Mvnw = Join-Path $RootDir "mvnw.cmd"
& $Mvnw -q -Dtest=PublicCalculatorTest test
if ($LASTEXITCODE -ne 0) {
    Write-Error "READINESS CHECK FAILED: compilation or a public test failed."
    exit 1
}

Write-Host "READINESS CHECK PASSED: test-count requirement and all public tests passed."
exit 0
