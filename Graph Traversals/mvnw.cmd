@echo off
REM Lightweight Maven wrapper for CS 2400.
REM Downloads Maven on first run, then reuses the cached copy.
setlocal EnableExtensions

set "SCRIPT_DIR=%~dp0"
if "%SCRIPT_DIR:~-1%"=="\" set "SCRIPT_DIR=%SCRIPT_DIR:~0,-1%"
set "PROPS_FILE=%SCRIPT_DIR%\.mvn\wrapper\maven-wrapper.properties"
set "DIST_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.14/apache-maven-3.9.14-bin.zip"

if exist "%PROPS_FILE%" (
  for /f "usebackq tokens=1,* delims==" %%A in ("%PROPS_FILE%") do (
    if /I "%%A"=="distributionUrl" set "DIST_URL=%%B"
  )
)

for %%I in ("%DIST_URL%") do set "ARCHIVE_NAME=%%~nxI"
set "MAVEN_DIR=%ARCHIVE_NAME:-bin.zip=%"
set "CACHE_ROOT=%USERPROFILE%\.m2\wrapper\dists\%MAVEN_DIR%"
set "MVN_CMD=%CACHE_ROOT%\%MAVEN_DIR%\bin\mvn.cmd"

if not exist "%MVN_CMD%" (
  powershell -NoProfile -ExecutionPolicy Bypass -File "%SCRIPT_DIR%\.mvn\wrapper\bootstrap-maven.ps1" -DistributionUrl "%DIST_URL%" -CacheRoot "%CACHE_ROOT%"
  if errorlevel 1 exit /b 1
)

call "%MVN_CMD%" %*
exit /b %ERRORLEVEL%
