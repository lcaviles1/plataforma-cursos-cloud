# Base de datos MySQL

La solución utiliza Amazon RDS MySQL como persistencia cloud.

## Orden de ejecución

1. `01_schema.sql`
2. `02_seed.sql`

## Variables requeridas por los microservicios

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `SPRING_PROFILES_ACTIVE=rds`

Las credenciales reales no deben almacenarse en Git.
