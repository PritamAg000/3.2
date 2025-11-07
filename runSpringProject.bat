@echo off
echo ===========================
echo   SPRING DI PROJECT RUNNER
echo ===========================

echo.
echo Compiling Java files...
javac -cp "lib/*" -d out src\com\example\*.java
if %errorlevel% neq 0 (
  echo.
  echo ❌ Compilation failed!
  pause
  exit /b
)

echo.
echo Running Spring Application...
java -cp "out;lib/*" com.example.MainApp
echo.
pause
