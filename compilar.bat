@echo off
echo ========================================
echo Compilador do Mod RF to MJ Converter
echo ========================================
echo.

echo [1/4] Verificando Java...
java -version
if %ERRORLEVEL% NEQ 0 (
    echo ERRO: Java nao encontrado!
    echo Por favor, instale Java JDK 8 antes de continuar.
    pause
    exit /b 1
)

echo.
echo [2/4] Configurando workspace...
call gradlew.bat setupDecompWorkspace
if %ERRORLEVEL% NEQ 0 (
    echo ERRO na configuracao do workspace!
    pause
    exit /b 1
)

echo.
echo [3/4] Compilando o mod...
call gradlew.bat build
if %ERRORLEVEL% NEQ 0 (
    echo ERRO na compilacao!
    pause
    exit /b 1
)

echo.
echo [4/4] Compilacao concluida!
echo.
echo O arquivo JAR esta em: build\libs\
echo.
pause
