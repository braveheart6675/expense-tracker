FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml ./

COPY expense-domain ./expense-domain
COPY expense-service ./expense-service
COPY expense-api ./expense-api
COPY expense-test ./expense-test

RUN mvn clean package -DskipTests -pl expense-api -am

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /app/expense-api/target/expense-api-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
