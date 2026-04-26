@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion
title Setup - APS Emergia Java

echo.
echo  =============================================
echo    Setup - APS Emergia Java
echo  =============================================
echo.

:: ─────────────────────────────────────────────
::  ETAPA 1 — Localizar ou instalar o JDK 21
:: ─────────────────────────────────────────────

echo  [1/3] Verificando Java 21...
echo.

set "JAVA_BIN="

:: 1a) Tentar ler JAVA_HOME do registro do sistema
for /f "tokens=* delims=" %%a in ('powershell -NoProfile -Command "[System.Environment]::GetEnvironmentVariable(\"JAVA_HOME\",\"Machine\")" 2^>nul') do set "REG_JAVA_HOME=%%a"
if not defined REG_JAVA_HOME (
    for /f "tokens=* delims=" %%a in ('powershell -NoProfile -Command "[System.Environment]::GetEnvironmentVariable(\"JAVA_HOME\",\"User\")" 2^>nul') do set "REG_JAVA_HOME=%%a"
)
if defined REG_JAVA_HOME (
    if exist "!REG_JAVA_HOME!\bin\javac.exe" (
        set "JAVA_BIN=!REG_JAVA_HOME!\bin"
    )
)

:: 1b) Tentar caminhos de instalação conhecidos
if not defined JAVA_BIN (
    for %%p in (
        "C:\Program Files\Microsoft\jdk-21.0.10.7-hotspot"
        "C:\Program Files\Microsoft\jdk-21.0.6.7-hotspot"
        "C:\Program Files\Java\jdk-21"
        "C:\Program Files\Eclipse Adoptium\jdk-21.0.10.7-hotspot"
        "C:\Program Files\Eclipse Adoptium\jdk-21.0.6.7-hotspot"
    ) do (
        if exist "%%~p\bin\javac.exe" (
            set "JAVA_BIN=%%~p\bin"
        )
    )
)

:: 1c) Tentar javac direto no PATH
if not defined JAVA_BIN (
    where javac >nul 2>&1
    if !ERRORLEVEL! == 0 (
        for /f "tokens=* delims=" %%a in ('where javac 2^>nul') do (
            if not defined JAVA_BIN (
                set "JAVAC_FULL=%%a"
                set "JAVA_BIN=!JAVAC_FULL:\javac.exe=!"
            )
        )
    )
)

:: 1d) JDK não encontrado — instalar via winget
if not defined JAVA_BIN (
    echo  Java 21 nao encontrado. Instalando Microsoft OpenJDK 21...
    echo  (Aprovacao de administrador pode ser solicitada)
    echo.
    winget install --id Microsoft.OpenJDK.21 --accept-source-agreements --accept-package-agreements
    if !ERRORLEVEL! neq 0 (
        echo.
        echo  ERRO: Falha ao instalar o JDK automaticamente.
        echo  Tente manualmente:
        echo    winget install --id Microsoft.OpenJDK.21
        echo  Ou baixe em: https://learn.microsoft.com/java/openjdk/download
        echo.
        pause
        exit /b 1
    )
    :: Ler JAVA_HOME atualizado do registro apos instalacao
    for /f "tokens=* delims=" %%a in ('powershell -NoProfile -Command "[System.Environment]::GetEnvironmentVariable(\"JAVA_HOME\",\"Machine\")"') do set "REG_JAVA_HOME=%%a"
    if defined REG_JAVA_HOME (
        set "JAVA_BIN=!REG_JAVA_HOME!\bin"
        echo.
        echo  OK: Java 21 instalado em !REG_JAVA_HOME!
    ) else (
        echo.
        echo  ERRO: JDK instalado mas JAVA_HOME nao encontrado.
        echo  Feche este terminal, abra um novo e execute setup.bat novamente.
        pause
        exit /b 1
    )
) else (
    echo  OK: Java encontrado em !JAVA_BIN!
)

:: ─────────────────────────────────────────────
::  ETAPA 2 — Compilar o projeto
:: ─────────────────────────────────────────────

echo.
echo  [2/3] Compilando o projeto...
echo.

:: Criar pasta de saida
if not exist "out\classes" mkdir "out\classes"

:: Listar todos os .java
dir /b /s "src\*.java" > _src_list.txt 2>nul
if !ERRORLEVEL! neq 0 (
    echo  ERRO: Nenhum arquivo .java encontrado em src\
    del _src_list.txt 2>nul
    pause
    exit /b 1
)

:: Compilar
"!JAVA_BIN!\javac" --enable-preview --release 21 -encoding UTF-8 -cp "lib\*" -d "out\classes" @_src_list.txt
if !ERRORLEVEL! neq 0 (
    echo.
    echo  ERRO: Falha na compilacao. Verifique os erros acima.
    del _src_list.txt 2>nul
    pause
    exit /b 1
)
del _src_list.txt 2>nul

:: Copiar recursos (imagens)
if not exist "out\classes\view\resources\imagens" mkdir "out\classes\view\resources\imagens"
xcopy /E /I /Y "src\view\resources" "out\classes\view\resources" >nul 2>&1

echo  OK: Compilacao concluida!

:: ─────────────────────────────────────────────
::  ETAPA 3 — Gerar run.bat
:: ─────────────────────────────────────────────

echo.
echo  [3/3] Gerando run.bat...

(
    echo @echo off
    echo "!JAVA_BIN!\java" --enable-preview -cp "out\classes;lib\*" Main
) > run.bat

echo  OK: run.bat criado!

:: ─────────────────────────────────────────────
::  Concluido
:: ─────────────────────────────────────────────

echo.
echo  =============================================
echo    Configuracao concluida com sucesso!
echo.
echo    Para iniciar o aplicativo execute:
echo      run.bat
echo  =============================================
echo.
pause
