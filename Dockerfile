FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/sistema-inventario-distribuido-0.0.1-SNAPSHOT.jar sistema-inventario-distribuido-0.0.1-SNAPSHOT.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "sistema-inventario-distribuido-0.0.1-SNAPSHOT.jar"]