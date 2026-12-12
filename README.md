# Hybrid E-Commerce Automation Testing Framework

A Java-based hybrid automation testing framework developed to automate and validate an e-commerce web application across **Desktop Web, REST APIs, and Android Mobile Web**.

The framework uses Selenium WebDriver for browser automation, RestAssured for API testing, Appium for Android mobile automation, TestNG for test execution, and Cucumber for Behaviour-Driven Development (BDD).

The project follows a reusable automation framework structure with separate test, page object, driver management, and configuration components.

---

## Project Overview

This project focuses on automating the major functionalities of an e-commerce application through multiple testing approaches.

The application under test is an e-commerce website built using React, Vite, Node.js, Express.js, and MongoDB.

Instead of testing only through the user interface, this framework combines UI, API, and mobile automation to validate application behaviour at different levels.

### Key Objectives

- Automate important e-commerce application workflows.
- Validate web application functionality using Selenium WebDriver.
- Perform REST API testing using RestAssured.
- Automate Android mobile browser workflows using Appium.
- Implement reusable test components using the Page Object Model.
- Organize and execute tests using TestNG and Maven.
- Implement BDD scenarios using Cucumber.
- Generate execution reports using Extent Reports.

---

## Application Under Test

**E-Commerce Website**

The application is a full-stack e-commerce website with a React-based frontend and Node.js backend.

### Application Technologies

| Component | Technology |
|---|---|
| Frontend | React.js |
| Build Tool | Vite |
| Backend | Node.js |
| Backend Framework | Express.js |
| Database | MongoDB |
| API Communication | REST APIs |
| Payment Integration | Razorpay |

### Application Functionalities

The application provides e-commerce features including:

- User registration and login
- Product listing and product details
- Product search
- Product category filtering
- Shopping cart management
- Wishlist management
- Order-related functionality
- Payment integration

---

## Automation Framework Technologies

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver 4.34.0 | Desktop browser automation |
| Appium Java Client 9.5.0 | Android mobile automation |
| UiAutomator2 | Android automation driver |
| RestAssured 5.5.6 | REST API automation |
| TestNG 7.11.0 | Test management and execution |
| Cucumber 7.20.1 | BDD test automation |
| Maven | Dependency and build management |
| Extent Reports 5.1.2 | Test execution reporting |
| Jackson 2.19.2 | JSON processing |
| Eclipse IDE | Development environment |
| ChromeDriver | Chrome browser automation |
| Android Emulator | Mobile browser testing |
| Git and GitHub | Version control and project hosting |

---

## Framework Architecture

The framework is organized into reusable components to make test development, maintenance, and execution easier.

### Major Components

**1. Base Test**

Provides common test setup and teardown functionality for desktop UI automation.

**2. Driver Management**

Manages browser and mobile driver initialization and termination.

- Selenium WebDriver for desktop Chrome.
- Appium AndroidDriver for Android Chrome.

**3. Page Object Model (POM)**

Stores page locators and reusable page interaction methods separately from test classes.

**4. Test Classes**

Contains test scenarios for different application functionalities.

**5. API Automation**

Uses RestAssured to send HTTP requests, validate responses, and verify API behaviour.

**6. BDD Automation**

Uses Cucumber feature files and step definitions to organize test scenarios in a business-readable format.

**7. Reporting**

Uses Extent Reports to present test execution information.

---

## Project Structure

The following is the logical structure of the framework. Individual package and file names may vary according to the final implementation.

```text
ecommerce-automation-framework/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/ecommerce/automation/
│   │           ├── base/
│   │           ├── pages/
│   │           │   └── mobile/
│   │           ├── mobile/
│   │           ├── utils/
│   │           └── config/
│   │
│   ├── test/
│   │   ├── java/
│   │   │   └── com/ecommerce/automation/
│   │   │       ├── tests/
│   │   │       │   ├── ui/
│   │   │       │   ├── api/
│   │   │       │   └── mobile/
│   │   │       ├── runners/
│   │   │       ├── stepdefinitions/
│   │   │       └── listeners/
│   │   │
│   │   └── resources/
│   │       └── features/
│   │
│   └── main/
│       └── resources/
│           ├── config.properties
│           └── config.properties.example
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## Automation Testing Modules

### 1. Desktop Web UI Automation – Selenium WebDriver

Selenium WebDriver is used to automate the e-commerce website through the Chrome browser.

The Page Object Model is used to separate page locators and reusable actions from test scripts.

**Functional areas covered:**

- Login functionality
- Registration validation
- Product search
- Category filtering
- Shopping cart operations
- Wishlist functionality

**Examples of validations:**

- Verify successful login.
- Verify product search results.
- Verify invalid search results.
- Verify category filtering.
- Verify products displayed in the shopping cart.
- Verify cart quantity and total.
- Verify product addition to wishlist.

### 2. REST API Automation – RestAssured

RestAssured is used to automate and validate REST API endpoints.

API tests validate server responses and application functionality without depending on browser interactions.

**Testing areas include:**

- HTTP request execution
- GET and POST request validation
- HTTP status code validation
- JSON response validation
- Product-related API testing
- Wishlist API testing
- Response assertions

The framework uses RestAssured with TestNG for structured API test execution.

### 3. Android Mobile Automation – Appium

Appium is used to automate the e-commerce application through Chrome on an Android emulator.

**Mobile testing environment:**

- Android Emulator
- Google Pixel 6 virtual device
- Android 16
- Chrome browser
- Appium Server
- UiAutomator2 driver

**Mobile workflows automated:**

- Open the e-commerce website.
- Verify the homepage.
- Search for products.
- Open product details.
- Verify product information.
- Validate guest-user Add to Cart behaviour.
- Perform mobile login.
- Add a product to the cart after authentication.
- Verify that the product appears in the cart.

**Important test scenarios:**

1. Verify that a guest user is redirected to the login page when attempting to add a product to the cart.
2. Verify that the appropriate login-required notification is displayed.
3. Verify successful mobile login.
4. Verify authenticated Add to Cart functionality.
5. Verify that the selected product appears in the cart.

### 4. Behaviour-Driven Development – Cucumber

Cucumber is included to implement BDD-based automation.

BDD allows test scenarios to be expressed in a readable Given-When-Then format.

Example:

```gherkin
Feature: Product Search

  Scenario: Search for an existing product
    Given the user opens the e-commerce website
    When the user searches for "Adidas Ultraboost 23"
    Then the matching product should be displayed
```

Feature files describe expected behaviour, while step definitions connect the scenarios to automation code.

### 5. Test Execution – TestNG and Maven

TestNG is used to organize, execute, and validate automation test cases.

Maven manages project dependencies, build lifecycle, and test execution.

The framework supports:

- Individual test execution
- Individual test method execution
- Test class execution
- Complete suite execution

### 6. Test Reporting – Extent Reports

Extent Reports is used to generate readable test execution reports.

The reporting implementation provides a structured view of test execution, including test names, execution status, timestamps, and duration.

Failure screenshots and reporting across different test types should be verified against the final report configuration before claiming complete integration.

---

## Environment Setup

### Prerequisites

Install the following software:

1. Java Development Kit (JDK 21)
2. Eclipse IDE
3. Apache Maven
4. Node.js and npm
5. MongoDB
6. Google Chrome
7. Android Studio and Android SDK
8. Appium Server
9. Git

### Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

Navigate to the project:

```bash
cd ecommerce-automation-framework
```

### Configure Java and Maven

Verify Java:

```bash
java -version
```

Verify Maven:

```bash
mvn -version
```

### Configure Test Credentials

Navigate to:

```text
src/main/resources/
```

Create a local `config.properties` file using the provided example:

```text
config.properties.example
```

Add your own test account credentials:

```properties
test.email=your_test_email@example.com
test.password=your_test_password
```

Do not commit the real `config.properties` file or expose test account credentials in GitHub.

---

## Application Setup

The automation framework requires the application under test to be available.

### Start the Backend

Start the Node.js backend from the application project directory using its configured start command.

The backend is expected to be available at:

```text
http://localhost:3000
```

Ensure MongoDB is running and accessible to the backend.

### Start the Frontend

Navigate to the e-commerce application directory:

```bash
cd /d D:\Automation_Project\ECommerce-website-main
```

Start Vite:

```bash
npx vite --host 0.0.0.0 --port 5173
```

The frontend should be available at:

```text
http://localhost:5173/
```

Keep the frontend and backend terminals running during test execution.

---

## Android Mobile Automation Setup

### Android SDK Configuration

Configure the Android SDK environment variables:

```text
ANDROID_HOME=D:\Android\Sdk
ANDROID_AVD_HOME=D:\Android\Avd
```

Start the Pixel 6 Android emulator.

Verify the connected emulator:

```bash
adb devices
```

### Configure ADB Reverse

Run:

```bash
adb reverse tcp:5173 tcp:5173
adb reverse tcp:3000 tcp:3000
```

The Android emulator accesses the local frontend through:

```text
http://10.0.2.2:5173/
```

### Start Appium Server

Start the Appium server:

```bash
appium --allow-insecure=uiautomator2:chromedriver_autodownload
```

The Appium server should be available at:

```text
http://127.0.0.1:4723/
```

Ensure the emulator and Appium server are running before executing mobile automation tests.

---

## Running the Automation Tests

Open the project directory in Eclipse or navigate to the project folder using a terminal.

### Run the Complete Test Suite

```bash
mvn clean test
```

This command cleans the previous build output and executes the configured TestNG test suite.

### Run a Specific Test Class

Example:

```bash
mvn -Dtest=SearchTest test
```

### Run a Specific Test Method

Example:

```bash
mvn -Dtest=SearchTest#testSearchNonExistingProduct test
```

### Run Mobile Add to Cart Tests

```bash
mvn -Dtest=MobileAddToCartTest test
```

### Run Mobile Login Test

```bash
mvn -Dtest=MobileLoginTest test
```

Ensure the application services are running before executing the relevant tests.

---

## Test Execution Results

The complete automation suite was successfully executed.

### Latest Successful Execution

| Metric | Result |
|---|---:|
| Total Test Cases | 45 |
| Passed | 45 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Execution Time | 6 minutes 55 seconds |
| Build Status | SUCCESS |

**Maven Build Result:**

```text
Tests run: 45, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

*These results represent the successful full-suite execution recorded on December 12, 2026.*

---

## Best Practices Followed

- Reusable page object classes.
- Separation of test logic and page interactions.
- Centralized driver management.
- Configuration-based test credentials.
- Maven dependency management.
- TestNG-based test execution.
- API response validation.
- Desktop and Android mobile automation.
- BDD scenario organization.
- Test execution reporting.

---

## Future Enhancements

Potential improvements for future versions include:

- Automated execution through Jenkins or GitHub Actions.
- Cross-browser testing.
- Parallel test execution.
- Improved failure screenshot integration.
- Centralized test data management.
- Enhanced API and UI test reporting.
- Execution against multiple environments.

---

## Author

**Dharun K S**

B.Tech – Computer Science and Business Systems

Rajalakshmi Engineering College

### Project Focus

Java Automation Testing | Selenium WebDriver | Appium | RestAssured | TestNG | Cucumber | Maven | API Testing | Mobile Testing

---

## License

This project is intended for educational purposes, automation testing practice, and portfolio demonstration.

