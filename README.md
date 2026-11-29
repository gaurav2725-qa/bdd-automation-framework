# BDD Automation Framework

Java-based BDD API test project using Maven, Cucumber/TestNG, REST Assured, and Allure.

## Requirements

- Java 17
- Maven
- An API key accepted by the configured ReqRes test API

## Configuration

Set `API_KEY` in your shell before running tests. Java reads process environment
variables directly; copying `.env.example` to `.env` does not load it automatically.

```powershell
$env:API_KEY = "<your API key>"
```

## Run

```powershell
mvn clean test
```

Allure results are written under `allure-results/`.