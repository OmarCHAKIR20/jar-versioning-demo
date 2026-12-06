# Runtime image for the app. Build the jar first (mvn package), then:
#   docker build -t jar-versioning-demo .
#   docker run -p 8080:8080 jar-versioning-demo
FROM eclipse-temurin:17-jre

WORKDIR /app

# Run as a normal user, not root
RUN groupadd --system app && useradd --system --gid app app

COPY target/*.jar app.jar

USER app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
