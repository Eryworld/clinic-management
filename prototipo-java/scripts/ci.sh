#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p resultados
rm -rf build
mkdir -p build
exec > >(tee resultados/ci.log) 2>&1
printf 'Commit: %s\n' "$(git rev-parse --short HEAD 2>/dev/null || echo sin-git)"
java -version
printf '\n[1/3] Compilacion\n'
javac --release 21 -encoding UTF-8 -d build ClinicManagement.java PruebasSemanaV.java
printf 'PASS compilacion\n\n[2/3] Regresion\n'
java -cp build PruebasSemanaV | tee resultados/pruebas.txt
grep -Fxq 'TOTAL: 30 pruebas aprobadas' resultados/pruebas.txt
printf '\n[3/3] Integracion de consola\n'
printf 'hola\n9\n2\n4\n3\n1\n0\n' | timeout 15s java -cp build ClinicManagement > resultados/consola.txt
grep -Fq 'ERROR: Debe ingresar un numero.' resultados/consola.txt
grep -Fq 'Opcion no valida.' resultados/consola.txt
grep -Fq 'ERROR: No se puede cancelar una cita completada.' resultados/consola.txt
grep -Fq 'Estado: Completada' resultados/consola.txt
grep -Fq 'Saliendo del sistema...' resultados/consola.txt
printf 'PASS integracion menu-dominio\n'
timeout 15s java -cp build ClinicManagement </dev/null > resultados/eof.txt 2>&1
grep -Fq 'Entrada finalizada. Saliendo del sistema...' resultados/eof.txt
printf 'PASS EOF sin entrada\n'
printf '2\n' | timeout 15s java -cp build ClinicManagement > resultados/eof-despues.txt 2>&1
grep -Fq 'Cita confirmada correctamente.' resultados/eof-despues.txt
grep -Fq 'Entrada finalizada. Saliendo del sistema...' resultados/eof-despues.txt
printf 'PASS EOF despues de confirmar\n'
printf '\nRESULTADO: 30 pruebas de regresion y 3 escenarios de integracion aprobados.\n'
