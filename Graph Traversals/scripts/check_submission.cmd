@echo off
setlocal
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0check_submission.ps1"
exit /b %ERRORLEVEL%
