FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/usuario-service-1.0.0.jar app.jar
EXPOSE 9001
ENTRYPOINT ["java", "-jar", "app.jar"]
