@echo off
echo Compiling Sports Club Management System...
cd src
javac -d ../bin entities/*.java enums/*.java exceptions/*.java interfaces/*.java management/*.java main/*.java
if errorlevel 1 goto :error
echo Compilation successful!
echo Running the application...
cd ../bin
java main.Main
goto :end
:error
echo Compilation failed! Please check for errors.
pause
:end