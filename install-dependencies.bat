@echo off
echo Installing Farm Assist Dependencies...
echo.

echo Installing Backend Dependencies (Maven)...
cd farm-assist-backend
mvn clean install -DskipTests
cd ..

echo.
echo Installing Frontend Dependencies (npm)...
cd farm-assist-frontend
npm install
cd ..

echo.
echo Installation Complete!
echo.
echo To start the application, run: start-app.bat
echo Or start components individually:
echo   Backend: cd farm-assist-backend && mvn spring-boot:run
echo   Frontend: cd farm-assist-frontend && npm start
echo.
pause
