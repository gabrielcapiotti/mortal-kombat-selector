@echo off
echo Iniciando Mortal Kombat Backend (JAR - Porta 8081)...
cd backend
if not exist target\character-selector-1.0.0.jar (
    echo Building JAR...
    call mvnw.cmd clean package -DskipTests
)
java -jar target\character-selector-1.0.0.jar
pause
