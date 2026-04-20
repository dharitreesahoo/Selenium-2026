# Selenium Test Automation Framework

## 📌 Initial Setup

Follow the steps below to set up the automation framework.

### 🔧 Prerequisites

* Install Eclipse IDE
* Install TestNG (via Eclipse Marketplace)
* Install Maven
* Install Jenkins (for CI/CD)

---

## 🚀 Project Setup

1. Create a Maven Project in Eclipse

2. Create proper folder structure:

   * `src/main/java`
   * `src/test/java`
   * `src/test/resources`

3. Update `pom.xml` with required dependencies:

   * Selenium Java
   * TestNG
   * Maven Compiler Plugin
   * Maven Surefire Plugin

---

## 🧱 Framework Structure

### BaseClass

Handles WebDriver setup and teardown.

```
BaseClass → driver setup / quit
```

### BaseTest

Handles TestNG annotations.

```
BaseTest → runs before/after each test
```

### Test Classes

Contain actual test cases.

```
Test class → actual test steps
```

---

## 🧪 Test Implementation

* Create `BaseTest` class
* Create test classes (e.g., `LoginTest`)
* Implement test methods using TestNG

---

## ⚙️ TestNG Configuration

1. Create `testng.xml`
2. Add test classes to `testng.xml`
3. Configure `testng.xml` in `pom.xml` (Surefire plugin)

---

## ▶️ Running Tests

### Using Maven (Command Line)

```
mvn test
```

---

## 🔄 Continuous Integration (CI)

### Jenkins Setup

1. Install Jenkins
2. Create a new job
3. Configure Maven build
4. Add build step:

```
mvn test
```

5. Run the job to execute tests

---

## 📁 Summary

This framework follows a layered structure:

* BaseClass → WebDriver management
* BaseTest → Test execution control
* Test Classes → Business test logic

---

## ✅ Notes

* Ensure all dependencies are correctly added in `pom.xml`
* Make sure WebDriver is configured properly
* Keep test cases modular and reusable

---
BaseTest
   ↓
BaseClass.setup(browser)
   ↓
DriverFactory.createDriver(browser)
   ↓
Chrome / Firefox / Edge driver created
   ↓
driver returned to BaseClass

This can be executed from TestNG.xml as the browser coming from testNG.xml not config.properties
POM + DriverFactory + Config + ThreadLocal + Parallel.