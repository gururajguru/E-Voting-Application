@echo off
REM Run script for E-Voting Application

if not exist bin (
    echo bin directory not found. Please run compile.bat first.
    pause
    exit /b 1
)

echo Starting E-Voting Application...
java -cp bin main.EVotingApp

pause
