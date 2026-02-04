# Skyscanner Task 2 – Dropwizard Microservice

This project is a small Dropwizard microservice created for the Skyscanner Software Engineering virtual experience (Task 2).

## What it does

It exposes a simple search endpoint that returns mock hotel and rental listings for a given city.

## Tech stack

- Java 21
- Dropwizard 4
- Maven
- JUnit 5

## How to run

```bash
mvn package
java -jar target/skyscanner-microservice-1.0.0.jar server src/main/resources/config.yml
```

The service runs on:

- App: http://localhost:8080
- Admin: http://localhost:8081

## API

```
GET /search?city=London
```

Example:

```bash
curl "http://localhost:8080/search?city=London"
```

## Tests

```bash
mvn test
```

