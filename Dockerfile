# Build stage
FROM maven:3.8.6-openjdk-17 AS build
WORKDIR /workspace
COPY . .
RUN ./mvnw package -DskipTests

# Run stage
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/target/*-runner.jar app.jar

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]
