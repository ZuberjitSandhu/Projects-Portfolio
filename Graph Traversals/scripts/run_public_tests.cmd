@echo off
setlocal
set "REPO_ROOT=%~dp0.."
set "TEST_FILTER=PublicGraphTraversalTest"
if not "%~1"=="" set "TEST_FILTER=PublicGraphTraversalTest#%~1"
pushd "%REPO_ROOT%"
call mvnw.cmd -q "-Dtest=%TEST_FILTER%" test
set "STATUS=%ERRORLEVEL%"
popd
exit /b %STATUS%
