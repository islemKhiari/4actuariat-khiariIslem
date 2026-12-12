FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/backend-1.0.0.jar.original app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
