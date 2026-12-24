@echo off
REM Instructor-controlled helper. Do not modify.
setlocal
set "ROOT_DIR=%~dp0.."
if "%~1"=="" (
  call "%ROOT_DIR%\mvnw.cmd" -q -Dtest=PublicCalculatorTest test
) else (
  call "%ROOT_DIR%\mvnw.cmd" -q -Dtest=PublicCalculatorTest#%~1 test
)
