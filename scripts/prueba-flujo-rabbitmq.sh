#!/usr/bin/env bash
set -euo pipefail

mkdir -p .run

CURSO_ID=1
ESTUDIANTE="estudiante-evidencia-$(date +%H%M%S)"

curl -fsS http://localhost:8081/api/health >/dev/null
curl -fsS http://localhost:8080/api/bff/health >/dev/null

docker exec cursos-rabbitmq \
  rabbitmqctl purge_queue cursos.inscripciones >/dev/null

docker exec cursos-rabbitmq \
  rabbitmqctl purge_queue cursos.errores >/dev/null

curl -fsS \
  -X POST \
  http://localhost:8080/api/bff/inscripciones \
  -H "Content-Type: application/json" \
  -d "{
    \"estudianteId\": \"$ESTUDIANTE\",
    \"cursoId\": $CURSO_ID
  }" \
  > .run/evidencia-publicacion.json

sleep 1

MENSAJES_ANTES=$(
  docker exec cursos-rabbitmq \
    rabbitmqctl -q list_queues name messages 2>/dev/null |
  awk '$1 == "cursos.inscripciones" {print $2}'
)

curl -fsS \
  -X POST \
  http://localhost:8080/api/bff/inscripciones/procesar-siguiente \
  > .run/evidencia-procesamiento.json

sleep 1

MENSAJES_DESPUES=$(
  docker exec cursos-rabbitmq \
    rabbitmqctl -q list_queues name messages 2>/dev/null |
  awk '$1 == "cursos.inscripciones" {print $2}'
)

curl -fsS \
  "http://localhost:8081/api/estudiantes/$ESTUDIANTE/inscripciones" \
  > .run/evidencia-persistencia.json

clear

echo "===================================================="
echo " EVIDENCIA RABBITMQ + BFF — GESTION DE CURSOS"
echo "===================================================="
echo

python3 - <<'PY'
import json

with open(".run/evidencia-publicacion.json") as archivo:
    publicacion = json.load(archivo)

mensaje = publicacion["mensaje"]

print("1. PRODUCTOR BFF")
print("   estado:", publicacion["estado"])
print("   idMensaje:", mensaje["idMensaje"])
print("   estudiante:", mensaje["estudianteId"])
print("   cursoId:", mensaje["cursoId"])
PY

echo
echo "2. COLA ANTES DE CONSUMIR"
echo "   cursos.inscripciones: $MENSAJES_ANTES mensaje(s)"
echo

python3 - <<'PY'
import json

with open(".run/evidencia-procesamiento.json") as archivo:
    procesamiento = json.load(archivo)

inscripcion = procesamiento["inscripcion"]

print("3. CONSUMIDOR BFF")
print("   estado:", procesamiento["estado"])
print("   inscripción id:", inscripcion["id"])
print("   estado inscripción:", inscripcion["estado"])
PY

echo
echo "4. COLA DESPUES DE CONSUMIR"
echo "   cursos.inscripciones: $MENSAJES_DESPUES mensaje(s)"
echo

python3 - <<'PY'
import json

with open(".run/evidencia-persistencia.json") as archivo:
    registros = json.load(archivo)

print("5. PERSISTENCIA VERIFICADA")
print("   registros encontrados:", len(registros))

if registros:
    print("   estudiante:", registros[0]["estudianteId"])
    print("   estado:", registros[0]["estado"])
PY

echo
if [ "$MENSAJES_ANTES" = "1" ] && [ "$MENSAJES_DESPUES" = "0" ]; then
  echo "RESULTADO: PRUEBA EXITOSA"
else
  echo "RESULTADO: REVISAR CONTEO DE COLAS"
  exit 1
fi

echo "===================================================="
