# jar-versioning-demo

A small Spring Boot app (Java 17) used to practice a CI pipeline with Jenkins.

## Endpoints

- `GET /` returns a greeting and the version of the running jar.
- `GET /uncovered-test` returns a greeting.
- `GET /actuator/health` returns the health check.

## Build and run locally

```sh
./mvnw clean package
java -jar target/jar-versioning-demo-*.jar
```

Then open http://localhost:8080.

## The Jenkins pipeline

`Jenkinsfile` runs on the agent labelled `docker` and does:

1. **Fetch code** from this repository.
2. **Build** the jar, stamping the version `1.0.<build number>` into `pom.xml`.
3. **Unit tests** with JUnit; JaCoCo records coverage.
4. **Checkstyle analysis** writes `target/checkstyle-result.xml`.
5. **Sonar analysis** sends the code, the test results, the coverage and the
   Checkstyle report to SonarQube.
6. **SONAR Quality Gate** fails the build if SonarQube rejects the code.
7. **Build Docker Image** from the `Dockerfile`, tagged with the version and `latest`.
8. **Push to Nexus Registry** at `localhost:8082`.

Slack gets a message in `#all-omar` whether the build passes or fails.

## Run the built image

```sh
docker login localhost:8082 -u admin
docker pull localhost:8082/jar-versioning-demo:latest
docker run -p 9090:8080 localhost:8082/jar-versioning-demo:latest
```

Then open http://localhost:9090. Port 9090 is used because Jenkins has 8080.

Pull a specific build with its version tag, for example
`localhost:8082/jar-versioning-demo:1.0.8`.
