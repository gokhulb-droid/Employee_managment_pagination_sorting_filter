This is an Employee management system using Pagination, sorting and filter.

Pagination: it is the process of spliting the large datasets into smaller sets to improve the performance and usability

Tech used:

Backend Framework

Spring Boot

Rapid setup for REST APIs

Embedded Tomcat server

Auto-configuration for JPA, security, etc.

2️⃣ Persistence / ORM

Spring Data JPA (Hibernate)

Maps Java objects (Employee entity) to database tables

Provides built-in repository methods like save(), findAll(), findById()

Supports custom queries (findBySalaryGreaterThan) and pagination/sorting

3️⃣ Database

H2 Database (In-Memory or File-based)

Easy to use for testing / development

URL example for file-based: jdbc:h2:file:./data/employee-db

Optionally MySQL/PostgreSQL for production

4️⃣ REST API

@RestController to expose endpoints like:

/api/employees → GET, POST, PUT, DELETE

/api/employees/high-salary → GET with pagination + sorting + filter

5️⃣ Request Handling

Spring MVC DispatcherServlet handles incoming requests

Pageable + Sort from Spring Data JPA to handle pagination + sorting automatically

6️⃣ Build Tool

Maven

Dependencies: spring-boot-starter-web, spring-boot-starter-data-jpa, h2 or mysql-connector-java

7️⃣ Java Version

Java 17+ recommended (you were using Java 22, works too)
