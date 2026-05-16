# CuraHealthAutomationFramework

Enterprise-style Selenium Java TestNG automation framework for the Cura Healthcare demo portal.

## Run

```bash
mvn clean test
```

## What is included

- Selenium WebDriver with WebDriverManager
- TestNG suite with parallel execution
- Page Object Model with private `By` locators
- Config-driven browser, URL, credentials, and waits
- WebDriverWait and FluentWait utilities, no `Thread.sleep()`
- JSON and Excel data utility support
- ExtentReports HTML report
- Custom dashboard: `reports/custom-dashboard.html`
- Screenshot capture on failure and retry
- Log4j2 logs under `logs/`

## Test Count

The suite contains 20 unique TestNG test methods across:

- Auth
- Appointment
- History
- Profile
- Form validation

## Excel Data Structure

Create `src/test/resources/testdata/loginData.xlsx` if you want to drive login cases from Excel.
The supported sheet format is:

| scenario | username | password | expected |
|---|---|---|---|
| validDemoUser | value from config.properties | value from config.properties | success |
| invalidUser | wrong.user | bad.password | Login failed! Please ensure the username and password are valid. |

The framework already includes an Apache POI utility. JSON data files are included and used by the provided tests.
