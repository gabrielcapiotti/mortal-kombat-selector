@echo off
echo ==========================================
echo   MORTAL KOMBAT CHARACTER SELECTOR
echo   Reiniciando Sistema Completo...
echo ==========================================

echo 1. Parando processos antigos...
taskkill /F /IM java.exe 2>nul

echo 2. Construindo Backend (JAR)...
cd backend
if not exist target\character-selector-1.0.0.jar (
    call mvnw.cmd clean package -DskipTests
) else (
    echo JAR ja existe. Pulando build para agilizar.
)

echo 3. Iniciando Servidor (Backend)...
start "MK Backend" java -jar target\character-selector-1.0.0.jar

echo 4. Aguardando inicializacao (15s)...
timeout /t 15

echo 5. Abrindo Frontend...
cd ..
start "" "frontend\index.html"

echo ==========================================
echo   SISTEMA INICIADO!
echo   Se o frontend der erro, aguarde e recarregue (F5).
echo ==========================================
pause
