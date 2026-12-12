# BDD Automation Framework

Java-based BDD API test project using Maven, Cucumber/TestNG, REST Assured, and Allure.

## Description and workflow

**Description:** A Java API testing project that connects Cucumber BDD scenarios with TestNG, REST Assured,
WireMock, and Allure.

**Workflow:**
1. Cucumber reads the feature scenarios and dispatches their step definitions.
2. Step definitions use REST Assured against the automatically started local WireMock API
   fixture.
3. TestNG runs the suite and Allure results are written to `allure-results/`.

**Run and validate:** Run `mvn clean test` for the local fixture suite. No external API or
   API key is required.

## Requirements

- Java 17
- Maven

## Configuration

The default suite starts a local WireMock API fixture automatically; no network
access or API key is required. To run against a real API, set `BASE_URL` to its
root URL and, if required, `API_KEY` in the shell. Java reads process environment
variables directly; copying `.env.example` to `.env` does not load it automatically.

```powershell
$env:BASE_URL = "https://your-api.example"
$env:API_KEY = "<your API key>"
```

## Run

```powershell
mvn clean test
```

Allure results are written under `allure-results/`.