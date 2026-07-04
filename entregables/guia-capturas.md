# Guía de capturas para la sustentación

## 1. Estructura del proyecto
Captura el árbol de carpetas principal con los microservicios y archivos Docker.

## 2. Compilación
Ejecuta:
```bash
mvn -DskipTests package
```
Captura la salida exitosa de Maven.

## 3. Docker Compose
Ejecuta:
```bash
docker compose up --build
```
Captura la consola mostrando los contenedores levantados.

## 4. Endpoints funcionando
Usa Postman o curl para probar:
- POST /usuarios/registro
- POST /usuarios/login
- POST /vacantes
- POST /postulaciones/1/1
- POST /evaluaciones/auto/1/1

## 5. Health checks
Captura los endpoints:
- http://localhost:8888/actuator/health
- http://localhost:8761/actuator/health
- http://localhost:8080/actuator/health

## 6. Base de datos
Muestra la creación de bases y tablas mediante el script SQL.
