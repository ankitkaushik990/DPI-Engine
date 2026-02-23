# Use Java 21 (matches your compiled jar)
FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

COPY target/dpi-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]