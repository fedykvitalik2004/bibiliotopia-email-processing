# Bibliotopia Email Processing

This is the Maven multi-module project for processing Bibliotopia purchase emails. It requires JDK 17 and uses Maven Wrapper.

## Build and tests

Run all unit and integration tests and generate coverage reports:

```bash
./mvnw clean verify
```

Unit tests use Surefire and match `*Test.java`. Integration tests use Failsafe in the `infrastructure` module and match `*IT.java`; place infrastructure integration tests in `infrastructure/src/test/java`.

Run only unit tests:

```bash
./mvnw clean verify -DskipITs
```

JaCoCo writes per-module reports under each module's `target/site/jacoco-unit` and `target/site/jacoco-integration` directories. Aggregate reports are generated under `boot/target/site/jacoco-unit-aggregate` and `boot/target/site/jacoco-integration-aggregate`. The integration report excludes application and domain namespaces.

## SonarQube

This project uses **SonarQube** to analyze code quality, detect potential bugs, and monitor security issues. You can run it locally using Docker.

Start the local SonarQube server:

```bash
docker-compose up
```

Run the scan:

```bash
./mvnw clean verify -Dcheckstyle.skip=true sonar:sonar \
  -Dsonar.projectKey=${projectKey} \
  -Dsonar.host.url=http://localhost:9001 \
  -Dsonar.token=${sonar_token}
```

The GitHub Actions workflow runs unit and integration tests on pushes and pull requests, publishes Surefire and Failsafe test reports, and uploads the JaCoCo coverage reports as workflow artifacts.
