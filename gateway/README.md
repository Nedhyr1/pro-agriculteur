# Gateway Service

Microservice Spring Cloud Gateway minimal pour développement local.

Prerequisites:
- Java 17
- Maven (or use the provided `mvnw` wrapper)

Build & run:
```bash
# using Maven wrapper
./mvnw clean package
./mvnw spring-boot:run

# or with installed Maven (Windows PowerShell)
mvn clean package
mvn spring-boot:run

# run jar
java -jar target/gateway-0.0.1-SNAPSHOT.jar
```

Actuator endpoints:
- Health: `http://localhost:8888/actuator/health`
- Gateway routes: `http://localhost:8888/actuator/gateway/routes`

Notes:
- The gateway uses Eureka for service discovery by default (defaultZone: `http://localhost:9095/eureka`). If you don't run a Config Server/Eureka, replace `lb://...` URIs in `src/main/resources/application.yml` by concrete `http://localhost:<port>` targets for testing.
- To import the Postman collection: open `postman/Gateway.postman_collection.json` and import into Postman.
