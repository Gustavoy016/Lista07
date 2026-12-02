FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/lista07-1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
