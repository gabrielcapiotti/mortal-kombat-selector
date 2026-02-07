@echo off
echo ========================================
echo   MORTAL KOMBAT - Character Selector
echo   Starting Backend Server...
echo ========================================
echo.

cd backend

echo Checking Maven wrapper...
if not exist "mvnw.cmd" (
    echo Maven wrapper not found! Installing...
    mvn -N wrapper:wrapper
)

echo.
echo Starting Spring Boot application...
echo Backend will be available at: http://localhost:8080
echo API endpoint: http://localhost:8080/api/characters
echo H2 Console: http://localhost:8080/h2-console
echo.
echo Press Ctrl+C to stop the server
echo.

call mvnw.cmd spring-boot:run

pause
