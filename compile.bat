@echo off
REM Compile script for E-Voting Application

echo Compiling E-Voting Application...
if not exist bin mkdir bin

javac -d bin src/model/*.java src/service/*.java src/ui/*.java src/main/*.java

if %errorlevel% equ 0 (
    echo.
    echo Compilation successful!
    echo.
    echo To run the application, execute: run.bat
) else (
    echo.
    echo Compilation failed!
    pause
)
