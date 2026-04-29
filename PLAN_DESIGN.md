# Plan And Design Document

## 1. Project Overview

This document defines the intended plan and design for the Admin Panel Selenium-Java automation framework described in `17th.pdf` and aligned to the code currently present in `AdminPanel-Application-main`.

The brief describes a Selenium-Java automation framework for a web-based admin dashboard with emphasis on maintainability, reusability, reporting, and end-to-end scenario coverage.

## 2. Problem Statement

From the PDF brief:

- Build a Selenium-Java automation framework for a demo admin dashboard
- Apply the Page Object Model
- Use TestNG for test execution
- Cover common admin-panel behaviors such as forms, tables, alerts, and frame-based components
- produce a clean and maintainable automation structure

The extracted brief also references these functional areas:

- Admin login and dashboard verification
- Data table operations including search, sort, and pagination
- Form submission using text fields, dropdowns, radio buttons, and date-style inputs
- Widget and UI component interaction
- Screenshot capture on failure

## 3. Solution Goal

Design a scalable UI automation framework that:

- Separates test logic from page interaction logic
- Minimizes duplicated Selenium code
- Supports clean reporting and diagnostics
- Makes it easy to add new admin workflows
- Can evolve from demo pages to a real admin product

## 4. Current State Assessment

The existing implementation already delivers a strong baseline framework.

Current capabilities:

- Maven project structure
- Selenium WebDriver integration
- Chrome browser execution
- TestNG suite orchestration
- Page Object Model implementation
- Fluent wait abstraction
- Extent Report generation
- Screenshot capture utility
- Coverage for forms, tables, alerts, dynamic elements, and frames

Current limitations:

- Browser support is limited to Chrome
- No data providers or external test datasets are used
- No login module or dashboard module exists
- No search, sorting, or pagination assertions for real admin tables
- No CI workflow or environment strategy is documented
- Assertions focus on demo sites rather than a unified admin application

## 5. Target Architecture

### 5.1 Layers

The framework should be organized into these layers:

1. Base layer
2. Driver layer
3. Page layer
4. Test layer
5. Utility and reporting layer

### 5.2 Component Design

`BaseTest`

- Starts and closes the browser for each test
- Loads the configured base URL

`DriverFactory`

- Creates browser-specific WebDriver instances
- Central place for browser configuration

`BasePage`

- Provides generic actions such as click, type, getText, JavaScript click, alert support, and shared wait access

`WaitUtils`

- Wraps fluent wait logic
- Handles delayed element visibility and stale element cases

Page classes

- Hold locators and business actions for each page or feature
- Keep Selenium operations away from test classes

Test classes

- Express the scenario flow
- Perform assertions
- Stay readable and short

Listener and report utilities

- Capture execution results
- Attach screenshots on failure
- Produce HTML reports

## 6. Functional Scope

### 6.1 Implemented Scope

Form module:

- Populate text inputs
- Select checkbox, radio button, multi-select, and dropdown values
- Submit a form and validate results

Table module:

- Validate static table visibility and headers
- Refresh dynamic table content and validate updates

Alert module:

- Handle alert accept
- Handle confirm accept and dismiss
- Send and validate prompt text

Dynamic controls module:

- Remove a checkbox
- Add it back
- Re-validate state transitions

Frame module:

- Switch into iframe content
- Interact within frames
- Return to default content safely

### 6.2 Target Scope From The Brief

Authentication:

- Admin login
- Invalid login handling
- Dashboard landing verification

Table operations:

- Search filtering
- Column sorting
- Pagination navigation
- Row-level action validation

Forms:

- Required field validation
- Invalid value validation
- Date input coverage
- Reset and edit flows

Widgets:

- Modal handling
- Cards and summary widgets
- Toggle and control validation

Reporting and execution:

- Screenshot evidence on failure
- Test grouping
- Data-driven execution
- Cross-browser coverage

## 7. Non-Functional Design Goals

- Maintainability through reusable page methods
- Readability through concise tests
- Stability through explicit waits
- Diagnostics through reports and screenshots
- Extensibility for future admin workflows

## 8. Proposed Folder Design

```text
AdminPanel-Application-main/
|-- pom.xml
|-- testng.xml
|-- reports/
|-- screenshots/
`-- src/
    |-- main/
    |   |-- java/com/srm/
    |   |   |-- base/
    |   |   |-- driver/
    |   |   |-- listeners/
    |   |   |-- pages/
    |   |   `-- utils/
    |   `-- resources/
    |       `-- config.properties
    `-- test/
        `-- java/com/srm/tests/
```

Future optional additions:

- `testdata/` for JSON, Excel, or CSV datasets
- `constants/` for application-wide values
- `enums/` for browser and environment types
- `retry/` for flaky test retry support

## 9. Execution Flow

1. TestNG starts a test method
2. `BaseTest` initializes WebDriver through `DriverFactory`
3. Base URL is opened
4. Test class creates the required page object
5. Page methods perform UI actions
6. Assertions validate observed behavior
7. Listener records success or failure
8. On failure, screenshot is captured and attached to the report
9. Driver is closed in teardown

## 10. Test Strategy

Recommended strategy:

- Smoke suite for critical navigation and login
- Functional suite for forms, tables, alerts, and widgets
- Regression suite for all supported admin flows
- Negative suite for invalid inputs and error conditions

Coverage style:

- One business intent per test
- Reusable page actions
- Assertions based on visible outcomes
- Small independent tests with predictable setup

## 11. Risk Areas

- Dynamic elements may create timing issues
- JavaScript-heavy pages may need fallback click strategies
- Demo site dependencies can cause external instability
- Hardcoded test data can reduce flexibility
- Single-browser execution may hide browser-specific defects

## 12. Improvement Plan

### Phase 1

- Clean up current documentation
- Keep the existing five feature modules stable
- Standardize naming and assertion messages

### Phase 2

- Add login and dashboard modules
- Add realistic table search, sort, and pagination scenarios
- Add date input and validation coverage

### Phase 3

- Add DataProvider or external test data support
- Add Firefox and Edge browser support
- Parameterize environments and base URLs

### Phase 4

- Add CI execution
- Archive reports as build artifacts
- Add tagging for smoke and regression runs

## 13. Acceptance View

The framework should be considered successful when it:

- Runs through Maven and TestNG without manual browser setup
- Uses page objects consistently
- Produces readable reports
- Captures screenshots for failures
- Covers the major admin panel interaction patterns from the brief
- Can be extended with new page modules without refactoring core code

## 14. Existing Execution Evidence

The repository already contains generated execution artifacts showing a successful run:

- 14 tests executed
- 14 tests passed
- 0 failures

This confirms that the baseline framework structure is working and usable as the foundation for the fuller brief implementation.

## 15. Conclusion

The current project already satisfies the core framework requirements of the assignment: Selenium-Java setup, TestNG orchestration, Page Object Model structure, reporting, waits, and reusable utilities.

To fully match the broader admin-panel brief, the next step is to move from demo interaction coverage to actual admin workflows such as login, dashboard verification, search, sorting, pagination, and richer input validation.
