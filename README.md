# Weather-Based Activity Recommender

## Project Overview

A Java-based microservice that suggests outdoor or indoor activities based on real-time weather data. The application uses the Open-Meteo API to fetch location-specific weather conditions and applies a custom scoring algorithm to determine the most suitable activity. Additionally, the service implements a mathematically-driven "anomaly scoring logic" to generate easter-egg activity suggestions. 

This project was built using **Java 21**, **Maven**, and **Quarkus**.

## Features

- **Real-Time Weather Integration**: Connects to the free Open-Meteo API using a reactive REST client to fetch current temperature and weather conditioning codes based on latitude and longitude coordinates.
- **Intelligent Activity Recommendation**: Processes the weather data to map temperatures and weather codes to logical activities:
  - Rainy/Stormy (Weather Code >= 51): *"Stay home and read a book"*
  - Sunny & Hot (Temp > 25°C, Code == 0): *"Go to the beach"*
  - Mild & Clear (Temp 15–25°C, Code 0 or 1): *"Go for a hike"*
  - Cold (Temp < 15°C): *"Visit a museum"*
- **Anomaly Scoring & Twin Primes Easter Egg**: Integrates mathematical processing (bitwise operations and prime number computations) to unpredictably modify recommendation output. If the weather score resolves to a twin prime (e.g. 5, 7, 11), the recommendation is reversed.
- **Health Check Endpoint**: Includes basic configuration verification checks to ensure external service URLs are mounted correctly.

## Technologies

- **Java 21**
- **Quarkus** - Supersonic Subatomic Java Framework
- **MicroProfile REST Client** - Type-safe REST client for API integrations
- **JUnit 5 / Mockito** - Unit testing frameworks
- **JaCoCo** - Code coverage reporting tool

## API Endpoints

### 1. Actvity Recommendation
Retrieves an activity recommendation based on coordinates.

**Endpoint:** `GET /activity`
**Parameters:**
  - `lat` (double, required) - Latitude of the target location.
  - `lon` (double, required) - Longitude of the target location.

**Example Request:**
```bash
curl -X GET "http://localhost:8080/activity?lat=52.52&lon=13.41"
```

### 2. Status Health Check
Checks if the required downstream REST client URLs are correctly loaded.

**Endpoint:** `GET /activity/status`

**Example Request:**
```bash
curl -X GET "http://localhost:8080/activity/status"
```

## Getting Started

### Prerequisites

- Java JDK 21+
- Apache Maven 3.9+ (or use the provided wrapper)

### Running the Application in Dev Mode

You can run your application in dev mode that enables live coding using:

```bash
./mvnw compile quarkus:dev
```
On Windows:
```cmd
mvnw.cmd compile quarkus:dev
```

### Testing the Application

To execute the unit tests across the service logic and client integrations:

```bash
./mvnw test
```

### Code Coverage

The project uses JaCoCo to track test coverage. You can check your test coverage reports generated after running tests. Open the following file in your browser:

`target/jacoco-report/index.html`

## Packaging and running the application

The application can be packaged using:
```bash
./mvnw package
```
It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory. Be aware that it's not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:
```bash
./mvnw package -Dquarkus.package.type=uber-jar
```

## Contributing

Make sure all tests pass and JaCoCo coverage remains strictly maintained whenever adding new business logic or REST clients.
