  FROM eclipse-temurin:21-jre
  WORKDIR /app
  COPY target/Example-0.0.1-SNAPSHOT.jar app.jar
  ENV SERVER_PORT=8081
  EXPOSE 8081
  ENTRYPOINT ["java", "-jar", "app.jar"]