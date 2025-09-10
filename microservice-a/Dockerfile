FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/microservice-a-1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
