# Automation Exercise Test Automation Framework

The project demonstrates best practices for building a maintainable, scalable, and reusable automation framework.

---

Technologies Used
- Java 21
- Selenium WebDriver 4
- TestNG
- Maven
- Page Object Model (POM)
- Allure Reports
- Log4j2
- Git & GitHub

---

## 📂 Project Structure

```
src
└── test
    └── java
        ├── base
        ├── config
        ├── constants
        ├── enums
        ├── factory
        ├── listeners
        ├── models
        ├── pages
        ├── testcases
        └── utilities
```

### Package Description

| Package | Description |
|----------|-------------|
| base | BasePage and BaseTest classes |
| config | Environment configuration (.properties) |
| constants | Application constant messages |
| enums | Enum classes (Gender) |
| factory | DriverFactory, UserFactory, PaymentCardFactory |
| listeners | TestNG Listener (Screenshots & Reporting) |
| models | Test data models (User, PaymentCard) |
| pages | Page Object classes |
| testcases | TestNG test classes |
| utilities | Config, Logging and helper utilities |

---

## ✨ Framework Features

- Page Object Model (POM)
- Fluent Interface (Method Chaining)
- Explicit Waits
- Configurable Browser & Environment
- Automatic Screenshot Capture on Failure
- Allure Reporting
- Log4j2 Logging
- Retry Analyzer for flaky tests
- User & PaymentCard Test Data Models
- Factory Pattern for test data creation
- Base Page with reusable Selenium methods
- Professional logging for every page action


## 📊 Reporting
The framework integrates **Allure Reports**.



## 📝 Logging
The framework uses **Log4j2** to generate detailed execution logs.


## 📷 Screenshot Capture
Screenshots are captured automatically whenever a test fails.



## ✅ Automated Test Scenarios

- User Registration
- User Login
- User Logout
- Search Product
- Add Products to Cart
- Place Order
- Delete Account

---

## ▶️ Running the Tests

Run all tests:

```bash
mvn clean test
```
-


## 👨‍💻 Author

**Salah Eldin Ebrahim Amin**


LinkedIn:
> Add your LinkedIn profile link here
