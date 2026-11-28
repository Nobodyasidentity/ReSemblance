@echo off
echo 1: Build ^| 2: Run Client ^| 3: Run Server ^| 4: Clean ^| 5: Refresh Dependencies
set /p c="Choose task: "
if "%c%"=="1" set t=build
if "%c%"=="2" set t=clean runClient -x test
if "%c%"=="3" set t=clean runServer -x test
if "%c%"=="4" set t=clean
if "%c%"=="5" set t=--refresh-dependencies
if not defined t exit /b

.\gradlew.bat %t% &&(
    .\gradlew.bat --stop
)||(
    .\gradlew.bat --stop
    echo Task failed. Press any key to continue...
    pause >nul
)