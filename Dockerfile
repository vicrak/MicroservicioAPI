# JDK 21 con Alpine Linux para una imagen ligera
FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
COPY target/microservicio-cliente-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]