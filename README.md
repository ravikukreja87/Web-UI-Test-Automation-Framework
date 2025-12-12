# Web UI Test Automation Framework

This is a comprehensive Test Automation Framework for Web UI testing, built using Java, Selenium, and Cucumber. It provides a robust foundation for creating and managing automated tests for web applications.

## Table of Contents

- [Overview](#overview)
- [Key Features](#key-features)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
- [Configuration](#configuration)
- [Writing Tests](#writing-tests)
  - [Feature Files](#feature-files)
  - [Step Definitions](#step-definitions)
  - [Page Objects](#page-objects)
- [Running Tests](#running-tests)
  - [Via Maven](#via-maven)
  - [Via TestNG Suite](#via-testng-suite)
- [Reporting](#reporting)
  - [Allure Reports](#allure-reports)
  - [Extent Reports](#extent-reports)
- [License](#license)

## Overview

This framework is designed to provide a scalable and maintainable solution for automating web UI tests. It follows the BDD (Behavior-Driven Development) approach with Cucumber and utilizes the Page Object Model (POM) design pattern to enhance test maintenance and reduce code duplication.

## Key Features

- **BDD Ready:** Uses Cucumber for writing tests in a human-readable format.
- **Page Object Model:** Promotes reusable and maintainable test code.
- **Cross-Browser Testing:** Supports multiple browsers like Chrome, Firefox, and Edge.
- **Parallel Execution:** Capable of running tests in parallel to speed up execution time.
- **Detailed Reporting:** Integrates with Allure and ExtentReports for comprehensive test reports.
- **Easy Configuration:** Centralized configuration for managing test environments and parameters.
- **Spring Boot Integration:** Leverages Spring Boot for dependency injection and managing application context.

## Technologies Used

- **Java:** Core programming language.
- **Selenium WebDriver:** For browser automation.
- **Cucumber:** For BDD and writing feature files.
- **TestNG:** As the test runner.
- **Maven:** For dependency management and build automation.
- **Spring Boot:** For dependency injection.
- **Allure:** For generating detailed test reports.
- **ExtentReports:** For creating interactive and detailed reports.
- **WebDriverManager:** For automatic management of browser drivers.
- **Lombok:** To reduce boilerplate code.
- **Owner:** For managing configuration properties.

## Project Structure

```
Web-UI-Test-Automation-Framework
├── .git
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── quantumheal
│   │   │           ├── QuantumHealApplication.java
│   │   │           ├── config
│   │   │           ├── driver
│   │   │           ├── hooks
│   │   │           ├── listener
│   │   │           ├── pages
│   │   │           ├── reporter
│   │   │           └── utils
│   │   └── resources
│   │       ├── config
│   │       └── log4j2.xml
│   └── test
│       ├── java
│       │   └── com
│       │       └── quantumheal
│       │           ├── config
│       │           ├── listener
│       │           ├── retry
│       │           ├── runner
│       │           └── stepdefs
│       └── resources
│           └── features
├── .gitignore
├── LICENSE
├── pom.xml
├── testng-cucumber.xml
├── testng-google.xml
└── testng.xml
```

- **`src/main/java`**: Contains the core framework code, including driver management, page objects, and utility classes.
- **`src/main/resources`**: Contains configuration files and other resources.
- **`src/test/java`**: Contains test-related code, including step definitions and test runners.
- **`src/test/resources`**: Contains feature files for Cucumber.
- **`pom.xml`**: Maven project object model file, defines project dependencies and build settings.
- **`testng.xml`**: TestNG suite file for running tests.

## Getting Started

### Prerequisites

- **Java Development Kit (JDK) 21** or higher.
- **Apache Maven** installed and configured.
- An IDE like **IntelliJ IDEA** or **Eclipse**.

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/Web-UI-Test-Automation-Framework.git
   ```
2. **Navigate to the project directory:**
   ```bash
   cd Web-UI-Test-Automation-Framework
   ```
3. **Install Maven dependencies:**
   ```bash
   mvn clean install
   ```

## Configuration

The framework uses the **Owner** library to manage configuration properties. The main configuration file is located at `src/main/resources/config/config.properties`.

You can configure the following properties:
- **`browser`**: The browser to use for testing (e.g., `chrome`, `firefox`).
- **`url`**: The base URL of the application under test.
- **`timeout`**: The implicit wait timeout in seconds.

## Writing Tests

### Feature Files

Create feature files in the `src/test/resources/features` directory. Write your test scenarios using Gherkin syntax.

**Example:** `google_search.feature`
```gherkin
Feature: Google Search

  Scenario: Perform a simple Google search
    Given I am on the Google search page
    When I search for "Test Automation"
    Then I should see the search results page
```

### Step Definitions

Implement the steps defined in your feature files in the `src/test/java/com/quantumheal/stepdefs` package.

**Example:** `GoogleSearchStepDefs.java`
```java
package com.quantumheal.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class GoogleSearchStepDefs {

    @Given("I am on the Google search page")
    public void iAmOnTheGoogleSearchPage() {
        // Implementation
    }

    @When("I search for {string}")
    public void iSearchFor(String query) {
        // Implementation
    }

    @Then("I should see the search results page")
    public void iShouldSeeTheSearchResultsPage() {
        // Implementation
    }
}
```

### Page Objects

Create page objects in the `src/main/java/com/quantumheal/pages` package to represent the pages of your web application.

**Example:** `GoogleSearchPage.java`
```java
package com.quantumheal.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoogleSearchPage {

    private WebDriver driver;

    @FindBy(name = "q")
    private WebElement searchBox;

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterSearchQuery(String query) {
        searchBox.sendKeys(query);
        searchBox.submit();
    }
}
```

## Running Tests

### Via Maven

You can run the tests using Maven from the command line.

```bash
mvn test
```

To run a specific TestNG suite file, you can use the `surefire.suiteXmlFiles` property.

```bash
mvn test -Dsurefire.suiteXmlFiles=testng-google.xml
```

### Via TestNG Suite

You can also run the tests by executing the TestNG suite files (`testng.xml`, `testng-google.xml`, `testng-cucumber.xml`) directly from your IDE.

## Reporting

### Allure Reports

After running the tests, you can generate an Allure report.

1. **Generate the report:**
   ```bash
   mvn allure:serve
   ```
2. This will generate the report and open it in your default web browser.

### Extent Reports

Extent reports are generated automatically in the `target/reports` directory after a test run. Open the `index.html` file in your browser to view the report.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
