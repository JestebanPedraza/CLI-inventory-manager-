
FROM eclipse-temurin:21-jdk-jammy

RUN groupadd -r appuser && useradd -r -g appuser appuser

WORKDIR /app

COPY target/simple-inventory-1.0.0.jar app.jar

RUN chown -R appuser:appuser /app

USER appuser

EXPOSE 8080

CMD ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]