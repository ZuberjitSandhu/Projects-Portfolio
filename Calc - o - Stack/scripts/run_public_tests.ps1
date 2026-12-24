# Instructor-controlled helper. Do not modify.
param([string]$Method = "")
$ErrorActionPreference = "Stop"
$RootDir = Split-Path -Parent $PSScriptRoot
$Mvnw = Join-Path $RootDir 'mvnw.cmd'
if ([string]::IsNullOrWhiteSpace($Method)) {
    & $Mvnw -q -Dtest=PublicCalculatorTest test
} else {
    & $Mvnw -q "-Dtest=PublicCalculatorTest#$Method" test
}
