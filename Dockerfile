FROM eclipse-temurin:21-jdk-jammy as builder

WORKDIR /app
COPY . .
RUN ./gradlew bootJar -x test

FROM eclipse-temurin:21-jre-jammy

WORKDIR /app
COPY --from=builder /app/app/build/libs/app-1.0-SNAPSHOT.jar app.jar
COPY app/src/main/resources/application.properties application.properties

EXPOSE 8080
ENTRYPOINT ["java", \
            "-jar", \
            "app.jar", \
            "--spring.config.location=file:./application.properties"]
