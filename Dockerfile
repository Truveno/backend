
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

RUN chmod +x mvnw

RUN ./mvnw dependency:go-offline

COPY src/ src/

RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-jre

WORKDIR /app

RUN useradd --system truveno

COPY --from=build /app/target/*.jar app.jar

USER truveno

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
