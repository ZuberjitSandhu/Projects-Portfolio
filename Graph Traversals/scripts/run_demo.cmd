@echo off
setlocal
set "REPO_ROOT=%~dp0.."
pushd "%REPO_ROOT%"
call mvnw.cmd -q -DskipTests compile exec:java
set "STATUS=%ERRORLEVEL%"
popd
exit /b %STATUS%
