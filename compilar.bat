@echo off
REM Script para configurar JAVA_HOME y compilar el proyecto

REM Buscar Java en localizaciones comunes
if exist "C:\Program Files\Java\jdk-17" (
    set JAVA_HOME=C:\Program Files\Java\jdk-17
    echo Encontrado JDK en: %JAVA_HOME%
) else if exist "C:\Program Files\Java\jdk-18" (
    set JAVA_HOME=C:\Program Files\Java\jdk-18
    echo Encontrado JDK en: %JAVA_HOME%
) else if exist "C:\Program Files\Java\jdk-19" (
    set JAVA_HOME=C:\Program Files\Java\jdk-19
    echo Encontrado JDK en: %JAVA_HOME%
) else if exist "C:\Program Files\Java\jdk-20" (
    set JAVA_HOME=C:\Program Files\Java\jdk-20
    echo Encontrado JDK en: %JAVA_HOME%
) else (
    echo No se encontró Java. Por favor instale Java 17 o superior.
    exit /b 1
)

REM Agregar Java al PATH
set PATH=%JAVA_HOME%\bin;%PATH%

REM Compilar el proyecto
echo.
echo Compilando proyecto Maven...
echo.
call mvnw.cmd clean compile

if %ERRORLEVEL% equ 0 (
    echo.
    echo Compilación exitosa!
    echo.
    echo El proyecto está listo para ejecutar en IntelliJ IDEA.
    echo.
    pause
) else (
    echo.
    echo Error durante la compilación.
    echo.
    pause
)

