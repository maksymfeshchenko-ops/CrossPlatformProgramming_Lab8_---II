@echo off
echo ==========================================
echo ЗАВДАННЯ 2: Компіляція класів конференції...
echo ==========================================
if not exist bin mkdir bin
javac -d bin src/conference/*.java src/confserver/*.java src/confclient/*.java
if %errorlevel% neq 0 (
    echo [ПОМИЛКА] Збірка завершилась невдало!
    pause
    exit /b %errorlevel%
)
echo [УСПІХ] Класи Завдання 2 скомпіловані в bin.
pause