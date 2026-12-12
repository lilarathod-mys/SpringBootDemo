# SpringBootDemo (STAGE 4)

Spring Boot training demo project for:
`D:\project\ICT training SDM\100 Hours Java Backend Developer Pedagogy\STAGE 4`

## Covers (mapped to Stage 4 topics)
- Spring Boot project setup / Maven (`pom.xml`, Spring Boot starter parent)
- Spring Boot application startup (`SpringBootDemoApplication`)
- Running Spring Boot app (main class / Maven)
- Configuration (`application.properties`, `application-dev.properties`, `@ConfigurationProperties`)
- Runner (`CommandLineRunner`)
- Spring MVC/Web with Thymeleaf (`HomeController`, templates)
- REST endpoints (`HelloRestController`)
- Spring Data JPA CRUD (`Product` entity/repository/service)
- MVC CRUD UI (`ProductController`, Thymeleaf pages)
- REST CRUD API (`ProductRestController`)

## Tech
- Java 17
- Spring Boot 3.3.5
- Spring Web, Thymeleaf, Spring Data JPA, Validation
- MySQL

## Prerequisites
- JDK 17+ (or JDK 21)
- Maven (or Eclipse Maven import)
- MySQL running locally

Default DB config (edit in `src/main/resources/application.properties` if needed):
- URL: `jdbc:mysql://localhost:3306/ict_jsp_servlet...`
- username: `root`
- password: `root`

## Run in Eclipse
1. `File` > `Import...` > `Maven` > `Existing Maven Projects`
2. Select: `D:\project\sourceCode\SpringBootDemo`
3. Finish (wait for dependency download)
4. Run `com.bri8.springbootdemo.SpringBootDemoApplication` as **Java Application**

## Run with Maven
```bash
mvn spring-boot:run
```

## URLs
- Home (UI): http://localhost:8081/
- Product CRUD (UI): http://localhost:8081/products
- Hello REST: http://localhost:8081/api/hello?name=Student
- Config REST: http://localhost:8081/api/config
- Products REST: http://localhost:8081/api/products

## Notes
- The project uses `spring.jpa.hibernate.ddl-auto=update` to auto-create/update the `products` table.
- For profile demo, run with `--spring.profiles.active=dev` (uses port `8082`).