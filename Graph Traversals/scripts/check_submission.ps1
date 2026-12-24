$ErrorActionPreference = 'Stop'
$RepoRoot = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$StudentTests = Join-Path $RepoRoot 'src\test\java\edu\cpp\cs2400\project3\GraphTraversalTest.java'
$TestCount = (Select-String -Path $StudentTests -Pattern '^\s*@Test(?:\s|$|\()').Count

if ($TestCount -lt 8) {
    Write-Error "GraphTraversalTest.java contains $TestCount active @Test methods; at least 8 are required."
}

$TodoMatches = Get-ChildItem (Join-Path $RepoRoot 'src\main\java') -Recurse -Filter '*.java' |
    Select-String -Pattern 'TODO: (breadth-first|depth-first|Add vertices|Add every directed edge|Build the assignment graph)'
if ($TodoMatches) {
    Write-Warning 'Required-source TODO markers remain. Review them before submission.'
}

Push-Location $RepoRoot
try {
    & .\mvnw.cmd -q test
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
    Write-Host 'Submission readiness check passed.'
}
finally {
    Pop-Location
}
