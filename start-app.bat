@echo off
echo Starting Farm Assist Application...
echo.

echo Starting Backend (Spring Boot)...
start "Farm Assist Backend" cmd /k "cd farm-assist-backend && mvn spring-boot:run"

timeout /t 10 /nobreak > nul

echo Starting Frontend (React)...
start "Farm Assist Frontend" cmd /k "cd farm-assist-frontend && npm start"

echo.
echo Both applications are starting...
echo Backend will be available at: http://localhost:8080
echo Frontend will be available at: http://localhost:3000
echo API Documentation: http://localhost:8080/swagger-ui.html
echo.
echo Press any key to exit this script (applications will continue running)
pause > nul
