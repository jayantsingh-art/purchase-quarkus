# Migration Notes: Spring Boot → Quarkus

## Quarkus Extensions Used
- `quarkus-resteasy-reactive-jackson` — JAX-RS routing with JSON support via RESTEasy Reactive
- `quarkus-hibernate-orm-panache` — ORM layer using Panache Repository pattern
- `quarkus-jdbc-h2` — H2 in-memory database driver

## Technical Challenges

The most significant challenge was migrating the data access layer from Spring Data JPA 
to Hibernate ORM with Panache. Spring Data JPA provides implicit save() behaviour — 
calling customerRepository.save(customer) explicitly persists changes. In Panache, 
entities managed within a @Transactional boundary are automatically persisted on commit, 
so the save() call had to be removed entirely to avoid errors.

The second challenge was ensuring the correct @Transactional annotation was used. 
Quarkus requires jakarta.transaction.Transactional, not the Spring equivalent 
(org.springframework.transaction.annotation.Transactional). Using the wrong import 
silently breaks transaction management, meaning the rollback on InsufficientFundsException 
would not work correctly.

## Running in Development Mode
./mvnw quarkus:dev