@echo off
setlocal

set "MAVEN_VERSION=3.9.11"
set "WRAPPER_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%"
set "MAVEN_HOME=%WRAPPER_HOME%\apache-maven-%MAVEN_VERSION%"
set "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"

if exist "%MAVEN_CMD%" goto run_maven

if not exist "%WRAPPER_HOME%" (
    mkdir "%WRAPPER_HOME%"
    if errorlevel 1 goto error_directory
)

set "MAVEN_ARCHIVE=%WRAPPER_HOME%\apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_URL=https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip"

where curl.exe >nul 2>nul
if errorlevel 1 goto error_curl
where tar.exe >nul 2>nul
if errorlevel 1 goto error_tar

echo Downloading Apache Maven %MAVEN_VERSION%...
curl.exe --fail --location --retry 2 --silent --show-error "%MAVEN_URL%" --output "%MAVEN_ARCHIVE%"
if errorlevel 1 goto error_download

tar.exe -xf "%MAVEN_ARCHIVE%" -C "%WRAPPER_HOME%"
if errorlevel 1 goto error_extract
if not exist "%MAVEN_CMD%" goto error_extract

:run_maven
call "%MAVEN_CMD%" %*
exit /b %ERRORLEVEL%

:error_directory
echo ERROR: Could not create Maven wrapper directory "%WRAPPER_HOME%".
exit /b 1

:error_curl
echo ERROR: curl.exe is required to download Maven but was not found.
exit /b 1

:error_tar
echo ERROR: tar.exe is required to extract Maven but was not found.
exit /b 1

:error_download
echo ERROR: Maven download failed. Check your internet connection and try again.
exit /b 1

:error_extract
echo ERROR: Could not extract Maven from "%MAVEN_ARCHIVE%".
exit /b 1
