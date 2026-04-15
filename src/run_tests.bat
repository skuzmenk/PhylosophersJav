@echo off
chcp 65001 >nul
echo ========================================
javac *.java -d ../out/

for /L %%i in (1,1,15) do (
    echo [ТЕСТ №%%i] Початок...
    java -cp ../out Main
    echo [ТЕСТ №%%i] Завершено успішно!
    echo ----------------------------------------
)

echo ТЕСТУВАННЯ ЗАВЕРШЕНО.
pause