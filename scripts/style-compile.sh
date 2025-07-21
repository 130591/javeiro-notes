#!/bin/bash

# Compila Tailwind CSS
echo "Compilando Tailwind CSS..."
npx tailwindcss -i ./src/main/resources/static/css/input.css -o ./src/main/resources/static/css/output.css --minify

if [ $? -eq 0 ]; then
  echo "[OK] output.css gerado com sucesso."
else
  echo "[ERRO] Falha ao compilar Tailwind CSS."
  exit 1
fi