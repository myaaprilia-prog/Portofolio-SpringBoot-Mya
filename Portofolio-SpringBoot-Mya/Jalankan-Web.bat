@echo off
cd /d "%~dp0"
echo Menjalankan Web Portofolio Spring Boot...
call mvnw.cmd spring-boot:run
pause
