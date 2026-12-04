# jar-versioning-demo

A small Spring Boot app (Java 17) for practicing jar versioning with Jenkins.

- `GET /` returns a greeting and the version from `pom.xml`.
- `GET /actuator/health` returns the health check.

## Build and run

```sh
./mvnw clean package
java -jar target/jar-versioning-demo-*.jar
```
