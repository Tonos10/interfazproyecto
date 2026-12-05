@echo off
cd /d "%~dp0"
if exist "dist\SistemaControlEscolar\SistemaControlEscolar.exe" (
    start "" "dist\SistemaControlEscolar\SistemaControlEscolar.exe"
) else (
    start "" javaw -jar "dist\SistemaControlEscolar.jar"
)
