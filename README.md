# OrangeHRM Test Automation

[![Selenium Cucumber Tests](https://github.com/ahmedhegazy545/orangehrm-selenium-cucumber/actions/workflows/selenium-tests.yml/badge.svg?branch=main)](https://github.com/ahmedhegazy545/orangehrm-selenium-cucumber/actions/workflows/selenium-tests.yml)

**[View the latest test report](https://ahmedhegazy545.github.io/orangehrm-selenium-cucumber/)**

UI test automation for the [OrangeHRM demo site](https://opensource-demo.orangehrmlive.com/), built with Selenium WebDriver, Java, Cucumber and TestNG. The Cucumber tests run every day on GitHub Actions.

## Highlights

- **Readable scenarios:** test cases are written in Gherkin (Given / When / Then).
- **Page Object Model:** locators and page actions are kept separate from the tests.
- **Parallel execution:** each scenario runs in its own browser, up to 3 at a time.
- **Configurable:** browser, headless mode, timeout and site address can be changed from the command line.
- **Screenshots on failure:** attached to the failed step in the Cucumber report.
- **Re-run failed tests:** a separate runner repeats only the scenarios that failed.
- **Continuous integration:** tests run in headless Chrome, failed scenarios get one retry, and the report is saved with each run.

## Tech stack

| Tool | Version | Used for |
|---|---|---|
| Java | 17 | Programming language |
| Selenium WebDriver | 4.55.0 | Browser automation |
| Cucumber | 8.1.0 | Gherkin scenarios and HTML report |
| TestNG | 7.10.2 | Test runner and assertions |
| Maven | 3.x | Build and dependencies |
| GitHub Actions | – | Continuous integration |
| Qodana | 2025.2 | Static code analysis |

## Test scenarios

The Cucumber suite runs 11 scenarios:

| Feature | Scenario | Expected result |
|---|---|---|
| Login | Valid credentials | The dashboard opens |
| Login | Wrong password; unknown username | "Invalid credentials" is shown |
| Login | Empty username; empty password; both empty | Exactly the empty fields are marked "Required" |
| Session | Log out | The login page opens |
| Session | Open the dashboard without logging in | The login page opens |
| User management | Search for an existing user | Only that user is listed |
| User management | Search for a user that does not exist | "No Records Found" is shown |
| User management | Choose to add a user | The "Add User" form opens |

An example from `login.feature`:

```gherkin
Scenario Outline: Login form is submitted with <case>
  When I log in with username "<username>" and password "<password>"
  Then these fields are marked as required: "<fields>"

  Examples:
    | case              | username | password | fields             |
    | no username       |          | admin123 | Username           |
    | no password       | Admin    |          | Password           |
    | both fields empty |          |          | Username, Password |
```

The `tests` package holds 7 more login and admin checks written in plain TestNG. They use the same page objects and are not part of the CI run.

## Project structure

```text
├── .github/workflows/
│   ├── selenium-tests.yml         # Runs the Cucumber tests
│   └── qodana_code_quality.yml    # Runs the code analysis
├── src/main/
│   ├── java/config/               # Reads the settings
│   ├── java/driver/               # Creates Chrome, Edge or Firefox
│   ├── java/pages/                # Page objects, with shared waits in BasePage
│   └── resources/config.properties
├── src/test/
│   ├── java/hooks/                # Browser setup, teardown and screenshots
│   ├── java/runners/              # TestRunner and FailedRunner
│   ├── java/stepdefinitions/      # Java code behind the Gherkin steps
│   ├── java/tests/                # Plain TestNG tests
│   └── resources/features/        # Gherkin scenarios
└── pom.xml
```

## Getting started

### Prerequisites

- JDK 17 or later
- Maven 3
- Google Chrome (Selenium Manager sets up the matching driver)

### Run the tests

```bash
git clone https://github.com/ahmedhegazy545/orangehrm-selenium-cucumber.git
cd orangehrm-selenium-cucumber
mvn test -Dtest=TestRunner
```

To re-run only the scenarios that failed in the last run:

```bash
mvn test -Dtest=FailedRunner
```

To run only some scenarios, filter by tag (`@smoke`, `@login`, `@session`, `@admin`):

```bash
mvn test -Dtest=TestRunner "-Dcucumber.filter.tags=@smoke"
```

### Settings

Defaults are in `src/main/resources/config.properties`. Override them with `-D`:

| Setting | Default | Example |
|---|---|---|
| `browser` | `chrome` | `-Dbrowser=firefox` (or `edge`) |
| `headless` | `false` | `-Dheadless=true` |
| `timeout.seconds` | `20` | `-Dtimeout.seconds=30` |
| `base.url` | OrangeHRM demo site | `-Dbase.url=https://...` |

## Reports

| Report | Location |
|---|---|
| Main run | `target/cucumber-report.html` |
| Re-run of failed scenarios | `target/cucumber-report-rerun.html` |

The report of the latest run on `main` is published at [GitHub Pages](https://ahmedhegazy545.github.io/orangehrm-selenium-cucumber/).

On GitHub, open a run in the [Actions tab](https://github.com/ahmedhegazy545/orangehrm-selenium-cucumber/actions) and download the `cucumber-report` artifact. Reports are kept for 14 days.

## Continuous integration

The test workflow runs daily, on every push to `main`, on every pull request into `main`, and manually from the Actions tab.

## Author

**Ahmed Hegazy**, QA Engineer

[LinkedIn](https://www.linkedin.com/in/ah-hegazy) · [GitHub](https://github.com/ahmedhegazy545)
