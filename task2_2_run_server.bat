@echo off
echo ==========================================
echo ЗАВДАННЯ 2: Запуск Сервера Конференції...
echo ==========================================
cd bin
java -Djava.security.policy=../java.policy confserver.ConferenceServer
pause