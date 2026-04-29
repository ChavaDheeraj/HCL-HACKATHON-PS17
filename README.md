# Admin Panel Selenium-Java Automation Framework

This repository contains documentation for the Admin Panel automation project described in `17th.pdf` and implemented in `AdminPanel-Application-main`.

The assignment brief is titled:

`Problem Statement 17: Admin Panel - Selenium-Java Test Automation Framework for a Web-Based Admin Dashboard`

The current implementation is a Maven-based Selenium and TestNG automation framework that uses the Page Object Model, fluent waits, Extent Reports, and automatic screenshot capture on failure.

## Project Structure

```text
17th/
|-- 17th.pdf
|-- README.md
|-- PLAN_DESIGN.md
`-- AdminPanel-Application-main/
    |-- pom.xml
    |-- testng.xml
    |-- reports/
    |-- screenshots/
    `-- src/
        |-- main/java/com/srm/
        |   |-- base/
        |   |-- driver/
        |   |-- listeners/
        |   |-- pages/
        |   `-- utils/
        `-- test/java/com/srm/tests/
```

## Objective

Based on the PDF brief, the hackathon objective is to evaluate:

- Selenium WebDriver fundamentals and browser automation
- Page Object Model design
- TestNG usage including annotations and listeners
- Handling tables, forms, alerts, dynamic elements, and frame-based pages
- Screenshot capture and reusable framework design

## Current Implementation Summary

The framework currently automates the following areas:

- Form submission flows
- Static and dynamic table checks
- JavaScript alert, confirm, and prompt handling
- Dynamic control behavior
- Iframe and frame navigation

The framework includes:

- `DriverFactory` for browser startup
- `BaseTest` for setup and teardown
- `BasePage` for shared page actions
- `WaitUtils` for fluent wait handling
- `TestListener` for Extent Report logging
- `ScreenshotUtil` for image capture on failure

## Tech Stack

- Java
- Maven
- Selenium 4
- TestNG
- WebDriverManager
- Extent Reports
- Apache POI

## Configuration

The runtime configuration is stored in:

[`AdminPanel-Application-main/src/main/resources/config.properties`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/AdminPanel-Application-main/src/main/resources/config.properties)

Current values:

```properties
browser=chrome
baseUrl=https://testpages.eviltester.com/styled/index.html
timeout=20
```

## Test Coverage

Implemented test classes:

- `FormTest`
- `TableTest`
- `AlertTest`
- `DynamicTest`
- `FrameTest`

Implemented test scenarios:

- Valid form submission
- Empty form submission
- Static table header validation
- Dynamic table refresh validation
- Alert acceptance
- Confirm accept flow
- Confirm dismiss flow
- Prompt input validation
- Dynamic checkbox remove flow
- Add then remove dynamic control flow
- Iframe content access
- Iframe interaction
- Nested frame access
- Switch back to main page after frame interaction

## Execution

Run the full suite from the project directory:

```powershell
mvn test
```

Run the TestNG suite directly:

```powershell
mvn test -DsuiteXmlFile=testng.xml
```

Project directory:

[`AdminPanel-Application-main`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/AdminPanel-Application-main)

## Reports

Generated outputs include:

- Extent report: [`AdminPanel-Application-main/reports/ExtentReport.html`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/AdminPanel-Application-main/reports/ExtentReport.html)
- TestNG report: [`AdminPanel-Application-main/test-output/index.html`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/AdminPanel-Application-main/test-output/index.html)
- Screenshots: [`AdminPanel-Application-main/screenshots`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/AdminPanel-Application-main/screenshots)

The latest available execution record in the repository shows:

- Total tests: 14
- Passed: 14
- Failed: 0

## Design Notes

The implementation follows a layered structure:

- Base layer for common setup and reusable browser actions
- Page layer for page-specific locators and interactions
- Test layer for assertions and scenario orchestration
- Utility layer for waits, configuration, screenshots, and reporting

This keeps the framework readable, reusable, and easier to extend.

## Known Gaps Against The PDF Brief

The assignment brief mentions admin login, dashboard verification, search, sorting, pagination, widget interaction, and richer form input coverage such as date inputs.

The current implementation instead targets public demo pages and currently does not include:

- A real admin authentication workflow
- Dashboard landing page verification
- Search and pagination flows
- Data-driven TestNG execution
- Cross-browser execution
- CI pipeline integration

## Recommended Next Steps

- Add login and dashboard page objects
- Add table search, sort, and pagination coverage
- Add date picker and richer form validation scenarios
- Externalize test data
- Support multiple browsers through configuration
- Add CI execution and result publishing

## Reference

Source brief:

- [`17th.pdf`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/17th.pdf)

Supporting design document:

- [`PLAN_DESIGN.md`](/abs/path/c:/Users/chava/Downloads/Hcl/17th/PLAN_DESIGN.md)
