@echo off
setlocal
cd /d "%~dp0\.."
if exist build rmdir /s /q build
mkdir build
javac -encoding UTF-8 -d build src\main\java\com\example\lab3\Program1.java src\main\java\com\example\lab3\Program2.java verification\IndependentVerification.java
if errorlevel 1 exit /b 1
java -cp build com.example.lab3.IndependentVerification
