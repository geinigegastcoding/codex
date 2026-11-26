@echo off
cd /d "%~dp0"
echo Starting Cutlab at http://127.0.0.1:4177
start "" http://127.0.0.1:4177
npm start
pause
