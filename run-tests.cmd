@echo off
setlocal
chcp 65001 >nul

pushd "%~dp0"
if errorlevel 1 exit /b 4

set "EXIT_CODE=0"

if defined HB_JAVA_HOME (
  set "JAVA_HOME=%HB_JAVA_HOME%"
) else (
  set "JAVA_HOME=%USERPROFILE%\.jdks\temurin-17.0.20"
)

if not exist "%JAVA_HOME%\bin\java.exe" (
  echo [HATA] JDK 17 bulunamadi: %JAVA_HOME%
  echo HB_JAVA_HOME ortam degiskenini kurulu JDK 17 dizinine ayarlayin.
  set "EXIT_CODE=5"
  goto finish
)

set "PATH=%JAVA_HOME%\bin;%PATH%"
set "gauge_java_home=%JAVA_HOME%"

if not defined HB_EMAIL (
  echo [HATA] HB_EMAIL ortam degiskeni tanimli degil.
  set "EXIT_CODE=2"
  goto finish
)

if not defined HB_PASSWORD (
  echo [HATA] HB_PASSWORD ortam degiskeni tanimli degil.
  set "EXIT_CODE=2"
  goto finish
)

where gauge >nul 2>nul
if errorlevel 1 (
  echo [HATA] Gauge PATH uzerinde bulunamadi.
  set "EXIT_CODE=3"
  goto finish
)

call mvn -q clean test-compile
if errorlevel 1 (
  set "EXIT_CODE=%errorlevel%"
  goto finish
)

gauge run specs\hepsiburada-shopping.spec
set "EXIT_CODE=%errorlevel%"

:finish
popd
exit /b %EXIT_CODE%
