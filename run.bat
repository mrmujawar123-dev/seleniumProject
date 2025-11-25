@echo off
set projectLocation=C:\Users\MUZAMMIL M\eclipse-workspace\TestNG
cd %projectLocation%
java -cp "%projectLocation%\bin;%projectLocation%\lib\*" org.testng.TestNG %projectLocation%\testng.xml
pause
