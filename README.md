# My2026APIFrameworkProject

REST API Test Automation Framework built using **Java**, **Rest Assured**, **TestNG**, and **Maven**, supporting parameterized XML test execution and automated CI/CD triggers via Jenkins and GitHub Webhooks.

---

## Tech Stack
* **Language:** Java
* **API Automation:** Rest Assured
* **Test Runner:** TestNG
* **Build & Dependency Management:** Maven (`pom.xml` with parameterized XML suite runner)
* **CI/CD & Source Control:** Git, GitHub (Webhooks), Jenkins, ngrok *(for exposing local Jenkins to GitHub)*
* **Reporting:** TestNG Default Reports,Extent Reports,Allure Reports.

---

## What Was Implemented / Key Features
* **Modular Framework Design:** Separated base configurations, API endpoints/routes, POJOs/payloads, utilities, and test classes for maintainability and reusability.
* **Parameterized XML Execution:** Configured `maven-surefire-plugin` in `pom.xml` to accept dynamic TestNG XML suite files via command-line parameters.
* **CRUD & Schema/Response Validation:** Automated validation of HTTP status codes, response bodies, headers, and response times using Rest Assured.
* **CI/CD Integration:** Configured a Jenkins job triggered automatically on every `git push` using GitHub Webhooks tunneled via `ngrok`.

---

## Project Structure
```text
My2026APIFrameworkProject
├── src
│   ├── main/java        # Utilities, config readers, base specs (if applicable)
│   └── test/java
│       ├── endpoints    # API route definitions & request methods
│       ├── payloads     # POJO classes / JSON request bodies
│       ├── tests        # TestNG test classes
│       └── utilities    # Data providers, listeners, helper utilities
├── testng.xml           # TestNG suite configuration
├── pom.xml              # Maven dependencies & Surefire XML parameterization
└── README.md
```

---

## Prerequisites
* **Java JDK** (11 or higher)
* **Maven** (3.x+)
* **Git**

---

## How to Run Tests

### 1. Run default test suite
```bash
mvn clean test
```

### 2. Run with a parameterized TestNG XML file
*(Update `-DsuiteXmlFile` to match the property name configured in your `pom.xml`)*
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

---

## CI/CD Setup (Jenkins + GitHub Webhook + ngrok)
1. Start the local **Jenkins** server on port `8080`.
2. Expose local Jenkins to the internet using **ngrok**:
   ```bash
   ngrok http 8080
   ```
3. Configure the **GitHub Webhook** in the repository (`Settings` → `Webhooks`) with Payload URL:
   ```text
   https://<your-ngrok-domain>/github-webhook/
   ```
4. Enable **GitHub hook trigger for GITScm polling** in the Jenkins job configuration so tests execute automatically on every push.
