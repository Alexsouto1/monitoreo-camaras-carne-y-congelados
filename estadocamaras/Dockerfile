# Usamos Java 21 (Alpine es más ligero)
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
# Copiamos el archivo que acabas de generar
COPY target/estadocamaras-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]