# Swagger Petstore API Automation

API testing project for the [Swagger Petstore](https://petstore.swagger.io/) REST API.

The project combines API automation using REST Assured and TestNG with a Postman collection for manual API testing.

## Coverage

- Pet, Store, and User endpoints
- Positive and negative test scenarios
- Data-driven tests using JSON test data
- JSON Schema validation
- End-to-end scenario
- Allure test reporting

## Tools

- Java 21
- Maven
- REST Assured
- TestNG
- JSON Schema Validator
- Allure
- Postman

## Run the tests

Run the regression suite:

```bash
mvn clean test
```

The suite is configured in `src/test/resources/suites/regression-suite.xml`.

View the Allure report:

```bash
allure serve allure-results
```

## Project structure

```text
src/
├── main/
│   ├── java/petstore/
│   │   ├── api/
│   │   └── utils/
│   └── resources/
│       └── schemas/
└── test/
    ├── java/petstore/
    │   ├── base/
    │   └── tests/
    └── resources/
        ├── suites/
        └── testdata/

postman/
allure-results/
```

## Postman

Import `postman/Petstore_API_postman_collection.json` into Postman to run the API requests manually.
