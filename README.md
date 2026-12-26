# OrangeHRM Test Automation

[![Selenium Cucumber Tests](https://github.com/ahmedhegazy545/Automation_OrangeHRM-/actions/workflows/Selenuim.yml/badge.svg?branch=main)](https://github.com/ahmedhegazy545/Automation_OrangeHRM-/actions/workflows/Selenuim.yml)

UI test automation for the [OrangeHRM demo site](https://opensource-demo.orangehrmlive.com/), built with Selenium WebDriver, Java, Cucumber and TestNG. The Cucumber tests run every day on GitHub Actions.

## Highlights

- **Readable scenarios:** test cases are written in Gherkin (Given / When / Then).
- **Page Object Model:** locators and page actions are kept separate from the tests.
- **Parallel execution:** each scenario runs in its own browser, up to 3 at a time.
- **Screenshots on failure:** attached to the failed step in the Cucumber report.
- **Re-run failed tests:** a separate runner repeats only the scenarios that failed.
- **Continuous integration:** tests run in headless Chrome, and the report is saved with each run.

## Tech stack

| Tool | Version | Used for |
|---|---|---|
| Java | 17 | Programming language |
| Selenium WebDriver | 4.54.0 | Browser automation |
| Cucumber | 8.1.0 | Gherkin scenarios and HTML report |
| TestNG | 7.10.2 | Test runner and assertions |
| Maven | 3.x | Build and dependencies |
| GitHub Actions | – | Continuous integration |
| Qodana | 2025.2 | Static code analysis |

## Test scenarios

The Cucumber suite covers login:

| Scenario | Expected result |
|---|---|
| Log in with a valid username and password | The dashboard opens |
| Log in with a valid username and a wrong password | An error message is displayed |

The project also contains earlier TestNG classes, `LoginTestCase` and `adminTestCase`. They are not part of the CI run.

## Project structure

```text
├── .github/workflows/
│   ├── Selenuim.yml               # Runs the Cucumber tests
│   └── qodana_code_quality.yml    # Runs the code analysis
├── src/main/java/Pages/           # Page objects
│   ├── LoginPage.java
│   └── DashBoardPage.java
├── src/test/java/
│   ├── hooks/Hooks.java           # Browser setup, teardown and screenshots
│   ├── runners/
│   │   ├── TestRunner.java        # Runs all scenarios
│   │   └── FailedRunner.java      # Re-runs failed scenarios
│   └── stepdefinitions/LoginSteps.java
├── src/test/resources/features/
│   └── login.feature              # Gherkin scenarios
└── pom.xml
```

## Getting started

### Prerequisites

- JDK 17 or later
- Maven 3
- Google Chrome (Selenium Manager sets up the matching driver)

### Run the tests

```bash
git clone https://github.com/ahmedhegazy545/Automation_OrangeHRM-.git
cd Automation_OrangeHRM-
mvn test -Dtest=TestRunner
```

To re-run only the scenarios that failed in the last run:

```bash
mvn test -Dtest=FailedRunner
```

To run without opening a browser window, set the environment variable `CI` to `true` before running the tests.

## Reports

| Report | Location |
|---|---|
| Main run | `target/cucumber-report.html` |
| Re-run of failed scenarios | `target/cucumber-report-rerun.html` |

On GitHub, open a run in the [Actions tab](https://github.com/ahmedhegazy545/Automation_OrangeHRM-/actions) and download the `cucumber-report` artifact. Reports are kept for 14 days.

## Continuous integration

The test workflow runs daily, on every push to `main`, on every pull request into `main`, and manually from the Actions tab.

## Author

**Ahmed Hegazy**, QA Engineer

[LinkedIn](https://www.linkedin.com/in/ah-hegazy) · [GitHub](https://github.com/ahmedhegazy545)
