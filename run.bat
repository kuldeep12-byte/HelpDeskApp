@echo off
setlocal enabledelayedexpansion

echo Setting up Helpdesk Application...

:: Create lib folder if it doesn't exist
if not exist "lib" mkdir lib

:: Download SQLite JDBC jar if it doesn't exist
if not exist "lib\sqlite-jdbc-3.45.1.0.jar" (
    echo Downloading SQLite JDBC driver...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.1.0/sqlite-jdbc-3.45.1.0.jar' -OutFile 'lib\sqlite-jdbc-3.45.1.0.jar'"
)

:: Create output directory for compiled class files
if not exist "out" mkdir out

echo Compiling Java source files...
if exist sources.txt del sources.txt

:: Find all .java files and enclose paths in quotes to handle spaces
for /f "delims=" %%F in ('dir /s /b src\*.java') do (
    echo "%%F" >> sources.txt
)

javac -d out -cp "lib\sqlite-jdbc-3.45.1.0.jar" @sources.txt

if %ERRORLEVEL% NEQ 0 (
    echo Compilation Failed!
    pause
    exit /b %ERRORLEVEL%
)

echo Compilation Successful. Launching Application...
java -cp "out;lib\sqlite-jdbc-3.45.1.0.jar" com.helpdesk.Main

pause
