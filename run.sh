#!/bin/bash
# Run script for E-Voting Application

if [ ! -d "bin" ]; then
    echo "bin directory not found. Please run compile.sh first."
    exit 1
fi

echo "Starting E-Voting Application..."
java -cp bin main.EVotingApp
