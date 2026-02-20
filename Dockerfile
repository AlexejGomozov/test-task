# Собираем jar внутри контейнера (чтобы у проверяющего не зависеть от локальной Java/Maven)
FROM maven:3.9.11-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package

# Минимальный рантайм-контейнер для запуска Spring Boot приложения
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]