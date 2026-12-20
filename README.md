# QA Web & API Test Automation Suite

A Maven + Java **Selenium WebDriver** and **TestNG** test automation suite using the **Page Object Model (POM)**, cross-browser configuration (`Chrome` / `Edge`), Java `HttpClient` REST API checks, a **Postman** collection, **20 manual test cases**, and **GitHub Actions CI**.

## Structure
- `src/test/java/com/qa/base/BaseTest.java` — Cross-browser WebDriver setup (`-Dbrowser=chrome|edge`, `-Dheadless=true`)
- `src/test/java/com/qa/pages/LoginPage.java` — Page Object Model with explicit `WebDriverWait`
- `src/test/java/com/qa/tests/WebLoginTest.java` — TestNG `@DataProvider` positive, negative & boundary UI tests
- `src/test/java/com/qa/tests/ApiValidationTest.java` — REST API status code (`200`, `201`, `404`) and payload assertions
- `postman/devflow_api_collection.json` — Importable Postman v2.1 API test collection with assertions
- `docs/manual_test_cases.csv` — 20 functional, negative, boundary, security, API, and cross-browser test cases
- `.github/workflows/ci.yml` — Automated headless CI pipeline running `mvn test`

## Run Locally (Requires JDK 17+ & Maven)
```bash
# Headless Chrome (default)
mvn test -Dbrowser=chrome -Dheadless=true

# Headless Edge
mvn test -Dbrowser=edge -Dheadless=true
```
