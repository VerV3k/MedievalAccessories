@echo off
echo Building MedievalAccessories for Minecraft 1.20.1 Forge...
gradle build
if errorlevel 1 (
  echo Build failed. Install Java 17 and Gradle 8.1+ and try again.
  pause
  exit /b 1
)
echo Finished. JAR is in build\libs\
pause
