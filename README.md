# banking-playwright-java

UI test automation suite for a banking web application using Playwright and Java.

## Tech Stack

- **Playwright** 1.66.1 — browser automation
- **Java** 21 — programming language
- **TestNG** — test framework
- **Maven** — build tool

## Project Structure

```
src/test/java/com/ui/automation/
├── base/
│   └── BaseTest.java          # Playwright setup/teardown (Browser, BrowserContext, Page)
├── pages/
│   ├── LoginPageObjects.java
│   ├── AccountSummaryPageObjects.java
│   ├── TransferMoneyPageObjects.java
│   └── ViewTransactionsPageObjects.java
└── tests/
    ├── LoginPageTest.java
    ├── AccountSummaryPageTest.java
    ├── TransferMoneyPageTest.java
    └── ViewTransactionsPageTest.java
```

## Pages Covered

| Page | Tests |
|---|---|
| Login | Successful login |
| Account Summary | Verify all elements |
| Transfer Money | Successful transfer |
| Transaction History | Table headers and row data validation |

## Key Concepts

- **Page Object Model** — locators and actions separated from test logic
- **BrowserContext** — isolated browser session per test class
- **Auto-wait** — Playwright waits for elements automatically before actions
- **AriaRole locators** — accessibility-first locator strategy using ARIA roles
- **Table iteration** — dynamic table validation using `locator.all()` and `allTextContents()`

## Prerequisites

- Java 21
- Maven
- Python (to serve the web app)
- WireMock mock server running on port 8089

## How to Run

**Step 1 — Start web app:**
```bash
cd ../banking-selenium-api-java/webapp
python -m http.server 3000
```

**Step 2 — Start WireMock:**
```bash
cd ../banking-selenium-api-java
mvn exec:java -Dexec.mainClass="com.seleniumproject.utils.StartMockServer"
```

**Step 3 — Run tests:**
```bash
mvn test
```

## Test Results

```
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```

## Related Repositories

- [banking-selenium-api-java](https://github.com/alokbarmanus/banking-selenium-api-java) — Selenium + REST Assured + WireMock + Spring Boot
- [banking-playwright-typescript](https://github.com/alokbarmanus/banking-playwright-typescript) — same test suite in TypeScript
