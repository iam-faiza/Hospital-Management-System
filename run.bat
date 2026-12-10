@echo off
rem Compiles everything in src\ into bin\ and starts the menu.
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
  echo [ERROR] javac not found. You need a JDK 17 or newer, not just a JRE.
  pause & exit /b 1
)
if not exist bin mkdir bin
javac -d bin src\*.java
if errorlevel 1 (
  echo [ERROR] Compilation failed.
  pause & exit /b 1
)
java -cp bin Main
pause
