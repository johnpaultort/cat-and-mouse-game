#!/bin/bash
# *******************************************************************************************************
# Author: John Paul Adolph Tortoledo
# Email: johnpaultort@csu.fullerton.edu
# Professor: Prof. Holliday
# CWID: 884477127
# Class: CPSC 223J
# Assignment: 6 - Cat and Mouse
# Due Date: December 18, 2025 @ 11:59 PM
#
# File: run.sh
#
# Statement of Purpose:
#   This script automates the compilation and execution of Cat and Mouse game.
#
# Program Description:
#   The script compiles all Java source files in the current directory. If the compilation succeeds,
#   it runs the main program (CatMouseMain). If any compilation errors occur, the script exits
#   and reports the issue to the user.
#
# Usage:
#   ./run.sh
# *******************************************************************************************************

echo "Compiling Cat and Mouse..."
javac CatMouseMain.java CatMousePanel.java CatMouseFrame.java
if [ $? -ne 0 ]; then
    echo "Compilation failed."
    exit 1
fi

echo "Running Cat and Mouse..."
java CatMouseMain