# Clinic Management — Semana VI
Prototipo académico Java 21 del componente de citas médicas, independiente de la aplicación Angular existente. Conserva el patrón State y corrige el cierre inesperado al finalizar la entrada de consola (EOF).

Ejecutar desde este directorio: `bash scripts/ci.sh` (JDK 21, Bash y GNU timeout).
El flujo CI valida la compilación, 30 pruebas de regresión y tres escenarios de integración, y publica los registros como artefacto resultados-ci. No valida la aplicación Angular.
