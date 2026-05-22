@echo off
echo ==========================================
echo ЗАВДАННЯ 2: Запуск Клієнта Конференції...
echo ==========================================
cd bin
java -Djava.security.policy=../java.policy confclient.ConferenceClient localhost
pause