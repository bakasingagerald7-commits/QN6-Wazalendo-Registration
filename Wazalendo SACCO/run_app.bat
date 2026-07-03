@echo off
javac MemberRegistrationForm.java DatabaseConnection.java
if errorlevel 1 pause & exit /b 1
java MemberRegistrationForm
pause
