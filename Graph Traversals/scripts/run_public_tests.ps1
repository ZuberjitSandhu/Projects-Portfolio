$ErrorActionPreference = 'Stop'
$RepoRoot = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$TestFilter = 'PublicGraphTraversalTest'
if ($args.Count -gt 0) {
    $TestFilter = "PublicGraphTraversalTest#$($args[0])"
}

Push-Location $RepoRoot
try {
    & .\mvnw.cmd -q "-Dtest=$TestFilter" test
    if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
}
finally {
    Pop-Location
}
