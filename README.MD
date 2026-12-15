# SumCalculator

A simple Gradle-based Java project implementing a `SumCalculator` utility class and unit tests using **JUnit 5**.

## Overview

The `SumCalculator` class provides a method `int sum(int n)` that calculates the sum of all positive integers from `1` to `n` inclusive:
- `sum(1)` → `1`
- `sum(3)` → `6` (`1 + 2 + 3`)
- `sum(0)` (or negative values) → throws `IllegalArgumentException`

## Project Structure

```text
goit-java-dev-m03/
├── build.gradle.kts
├── settings.gradle.kts
└── src/
    ├── main/java/ua/goit/
    │   └── SumCalculator.java
    └── test/java/ua/goit/
        └── SumCalculatorTest.java
```

## Prerequisites

- Java 17 or higher
- Gradle (or use the included Gradle Wrapper `./gradlew`)

## Running Tests

To run the JUnit 5 test suite from the terminal, execute:
```bash
./gradlew test
```
(Or `gradle test` if Gradle is installed globally on your machine).
