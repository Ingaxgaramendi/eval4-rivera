# RecruitAI

Proyecto universitario simple de un ATS con microservicios usando Spring Boot 3, Spring Cloud, MySQL, Docker y Docker Compose.

## Módulos

- config-server
- eureka-server
- api-gateway
- usuario-service
- vacante-service
- evaluacion-service

## Requisitos

- Java 21
- Maven
- Docker
- Docker Compose

## Ejecutar

```bash
mvn -DskipTests package
docker compose up --build
```

## Endpoints principales

- Usuarios: /usuarios/registro, /usuarios/login, /usuarios
- Vacantes: /vacantes
- Postulaciones: /postulaciones/{usuarioId}/{vacanteId}
- Evaluaciones: /evaluaciones/auto/{usuarioId}/{vacanteId}

## Observaciones

- La autenticación es simple con usuario y contraseña almacenados en la base de datos.
- La evaluación se genera automáticamente con puntaje aleatorio entre 60 y 100.
- Si evaluacion-service está caído, vacante-service responde con el mensaje de fallback de Resilience4j.
