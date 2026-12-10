#!/bin/bash
# Compiles everything in src/ into bin/ and starts the menu.
cd "$(dirname "$0")" || exit 1
if ! command -v javac >/dev/null 2>&1; then
  echo "[ERROR] javac not found. Install a JDK 17 or newer (check with: javac -version)."
  exit 1
fi
mkdir -p bin
javac -d bin src/*.java || { echo "[ERROR] Compilation failed."; exit 1; }
java -cp bin Main
