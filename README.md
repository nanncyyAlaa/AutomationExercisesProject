#  Automation Exercises Test Automation Project

This repository contains an **end-to-end test automation framework** for
 **[https://automationexercise.com](https://automationexercise.com)**

Built using:

* **Java**
* **Selenium WebDriver**
* **TestNG**
* **Maven**
* **Allure Report**
* **Page Object Model (POM)**

---

##  Project Structure

```
src
├── main
│   ├── java
│   │   ├── pages        # Page Object classes
│   │   └── utiles       # Utilities (driver, waits, JS, helpers)
│   └── resources        # Config files
│
├── test
│   ├── java
│   │   └── testPackage  # TestNG test classes (TC01 → TC26)
│   └── resources
│
target                  # Generated files (Allure, compiled code)
│
pom.xml                 # Maven dependencies
testng.xml              # TestNG suite configuration
.gitignore
```

---

##  Framework Design

* **Page Object Model (POM)**
* Clear separation between:

  * Pages
  * Tests
  * Utilities
* Reusable methods
* Test grouping with TestNG

---

##  Test Coverage

The framework covers:

### 🔹 UI Tests

* Scroll up (with & without arrow)
* Subscription section
* Home page validation

### 🔹 Product Tests

* View products
* Product details
* Search products
* Add reviews
* Category & brand products

### 🔹 Cart Tests

* Add to cart
* Remove products
* Verify quantity
* Cart persistence after login

### 🔹 Checkout Tests

* Register before checkout
* Register during checkout
* Login before checkout
* Verify address details
* Place order
* Download invoice

---

##  TestNG Groups Used

```java
smoke
regression
cart
checkout
product
ui
```

Example:

```java
@Test(groups = {"cart", "regression"})
```

---

##  Technologies Used

| Tool          | Description           |
| ------------- | --------------------- |
| Java          | Programming language  |
| Selenium      | Browser automation    |
| TestNG        | Test framework        |
| Maven         | Dependency management |
| Allure        | Reporting             |
| IntelliJ IDEA | IDE                   |

---

##  How to Run Tests

### 1️⃣ Run all tests

```bash
mvn clean test
```

### 2️⃣ Run specific group

```bash
mvn clean test -Dgroups=cart
```

---


 Allure Report
 ## <img width="1688" height="905" alt="Screenshot 2026-01-13 094043" src="https://github.com/user-attachments/assets/eae749e2-c8c4-42fb-95fe-eca0302bb3b6" />

### 🔹 Generate & Open Report

```bash
allure serve target/allure-results
```

### 🔹 Features

* Test status (Passed / Failed / Skipped)
* Grouped test execution
* Execution timeline
* Detailed failure info

