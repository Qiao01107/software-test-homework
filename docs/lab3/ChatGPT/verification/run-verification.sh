#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
rm -rf build
mkdir -p build
javac -encoding UTF-8 -d build \
  src/main/java/com/example/lab3/Program1.java \
  src/main/java/com/example/lab3/Program2.java \
  verification/IndependentVerification.java
java -cp build com.example.lab3.IndependentVerification
