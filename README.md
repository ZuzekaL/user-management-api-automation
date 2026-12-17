# User Management API Automation

## 1. Project Overview

This project focuses on automating the User Management API using Java and Rest-Assured.

The objective is to validate the user management lifecycle, including retrieving groups, registering users, approving accounts, assigning user roles and verifying authentication.

The framework also integrates GitHub Actions for Continuous Integration (CI) and Allure for test reporting.

## 2. Technology Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Programming language |
| Rest-Assured | 6.0.0 | API automation |
| Maven | — | Dependency and build management |
| TestNG | 7.12.0 | Test execution and assertions |
| Allure TestNG | 2.35.3 | Test reporting |
| JavaFaker | 1.0.2 | Test data generation |
| Jackson Databind | 2.20.1 | JSON serialization |
| dotenv-java | 3.2.0 | Environment configuration |
| GitHub Actions | — | CI/CD automation |

### Maven Plugins

The project uses the following Maven plugins:

- Maven Compiler Plugin 3.14.1
- Maven Surefire Plugin 3.5.4
- Allure Maven Plugin 2.15.0

## 3. Prerequisites

Before running the project, ensure the following are installed:

- Java Development Kit (JDK) 21
- Apache Maven
- Git
- An IDE such as IntelliJ IDEA (optional)

Verify your installations:

```bash
java -version
mvn -version
git --version
```

## 4. Clone the Repository

Clone the project using the repository URL provided by the repository owner:

```bash
git clone <repository-url>
```

Navigate into the project directory:

```bash
cd user-management-api-automation
```

## 5. Environment Configuration

The framework uses environment variables to configure the API connection and Super Admin authentication.

Create a `.env` file in the project root directory.

Use the following structure:

```properties
BASE_URL=your_api_base_url
ADMIN_EMAIL=your_admin_email
ADMIN_PASSWORD=your_admin_password
```

Replace the placeholder values with the appropriate API URL and authorised Super Admin credentials.

**Important:**
- Never commit your `.env` file or actual credentials to GitHub.
- The `.env.example` file is provided as a configuration template.
- Ensure that the `.env` file is included in `.gitignore`.

### GitHub Actions Secrets

For CI/CD execution, configure the following repository secrets under GitHub repository Settings → Secrets and variables → Actions:

- `BASE_URL`
- `ADMIN_EMAIL`
- `ADMIN_PASSWORD`

These secrets allow the workflow to authenticate without exposing credentials in the source code.

## 6. Framework Structure

```text
src/test/java/
├── commons/
│   └── Paths.java
├── config/
│   ├── ApiConfig.java
│   ├── AuthManager.java
│   └── EnvironmentConfig.java
├── payloadBuilder/
│   ├── UserPayloadBuilder.java
│   └── AdminPayloadBuilder.java
├── requestBuilder/
│   ├── AdminRequestBuilder.java
│   ├── GroupRequestBuilder.java
│   └── UserRequestBuilder.java
├── userTests/
│   ├── AdminLoginTest.java
│   ├── ApproveUserTest.java
│   ├── GetGroupsTest.java
│   ├── RegisterUserTest.java
│   ├── TestDataGeneratorTest.java
│   ├── UpdateUserRoleTest.java
│   └── UserPayloadBuilderTest.java
└── utils/
    └── TestDataGenerator.java
```

### Framework Components

- **Commons:** Stores API endpoint paths.
- **Config:** Manages environment settings, API configuration and authentication.
- **Payload Builders:** Construct request payloads.
- **Request Builders:** Handle API requests and communication with endpoints.
- **User Tests:** Contain automated test scenarios and assertions.
- **Utils:** Provides reusable test data generation functionality.

## 7. Automated Test Scenarios

The framework covers the following API operations:

1. Retrieve available user groups.
2. Register a new user using unique test data.
3. Verify successful user registration.
4. Approve the newly registered user using Super Admin authentication.
5. Assign the Admin role to the approved user.
6. Log in using the newly created user.
7. Verify successful authentication.
8. Verify that the user has the Admin role.

Additional tests validate test data generation, payload construction and Super Admin authentication.

## 8. Running the Tests

Run all automated tests:

```bash
mvn clean test
```

Run a specific test class:

```bash
mvn -Dtest=RegisterUserTest test
```

Run an individual test method:

```bash
mvn -Dtest=AdminLoginTest#adminLoginTest test
```

Run a specific test class with a clean build:

```bash
mvn clean -Dtest=GetGroupsTest test
```

## 9. Allure Reporting

The framework uses Allure TestNG to capture and present test execution results.

Generate the Allure HTML report:

```bash
mvn io.qameta.allure:allure-maven:2.15.0:report
```

The generated report is available at:

```text
target/site/allure-maven-plugin/index.html
```

The report provides test execution information, results and recorded test steps.

## 10. Continuous Integration and Delivery

The project uses GitHub Actions to automate test execution.

The workflow is configured to:

- Execute tests whenever changes are pushed to the `main` branch.
- Run automated tests daily at midnight South African time.
- Allow manual workflow execution.
- Generate Allure reports after test execution.
- Upload test results and HTML reports as GitHub Actions artifacts.

Workflow configuration file:

```text
.github/workflows/api-automation.yml
```

Allure report artifacts are retained for 14 days.

The workflow can be accessed under the **Actions** tab of the project repository.

## 11. Project Status

The API automation framework has been implemented with automated user management scenarios, reusable request and payload builders, environment configuration, authentication management, test data generation, Allure reporting and GitHub Actions integration.

## 12. Author

**Zuzeka Leso**

GitHub: ZuzekaL