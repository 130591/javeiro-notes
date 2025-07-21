#!/bin/sh
echo "Iniciando inotifywait para hot reload..."
while inotifywait -r -e modify /app/src/main/; do
  echo "Mudança detectada, recompilando..."
  ./mvnw compile -DskipTests
done &
./mvnw spring-boot:run