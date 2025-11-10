#!/bin/bash
# Compile script for E-Voting Application

echo "Compiling E-Voting Application..."
mkdir -p bin

javac -d bin src/model/*.java src/service/*.java src/ui/*.java src/main/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "Compilation successful!"
    echo ""
    echo "To run the application, execute: ./run.sh"
else
    echo ""
    echo "Compilation failed!"
    exit 1
fi
