@echo off
REM Compile all Java files
javac -d bin -cp "D:\Pratik\java_project\backend\lib\mysql-connector-j-9.4.0.jar" src\model\*.java src\dao\*.java src\main\Main.java

REM Run the program
java -cp "bin;D:\Pratik\java_project\backend\lib\mysql-connector-j-9.4.0.jar" main.Main

REM Keep the console open
pause
