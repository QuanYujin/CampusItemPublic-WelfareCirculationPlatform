FROM maven:3.9.6-eclipse-temurin-8 AS builder

WORKDIR /app

COPY settings.xml /root/.m2/settings.xml
COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM openjdk:8-jre-alpine

WORKDIR /app

COPY --from=builder /app/target/campus-share-1.0.0.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
