# Basis-Image: ein schlankes Linux mit Java 21 Runtime
FROM eclipse-temurin:21-jre

# Das gebaute JAR ins Image kopieren
COPY target/workshop-0.0.1-SNAPSHOT.jar /app.jar

# Der Container hört auf Port 8080
EXPOSE 8080

# Was beim Start des Containers ausgeführt werden soll
ENTRYPOINT ["java", "-jar", "/app.jar"]
