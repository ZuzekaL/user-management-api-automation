# User Management API Automation

## Project Overview

This project focuses on automating the User Management API using Java and Rest-Assured.

The objective is to validate the user management workflow, including registration, administrator approval, role assignment and authentication.

## Technology Stack

- Java 21
- Rest-Assured
- Maven
- TestNG
- Allure Reports
- GitHub Actions
- IntelliJ IDEA

## API Test Scenarios

1. Retrieve available user groups.
2. Register a new user using unique user details.
3. Select the **Do Not Use** group.
4. Verify successful registration.
5. Approve the newly registered user using a Super Admin account.
6. Assign the Admin role to the newly registered user.
7. Log in using the newly registered user.
8. Verify successful authentication.
9. Verify that the user's assigned role is Admin.

## Framework Structure

The framework will use a modular structure with separate packages for configuration, request builders, payload builders, test classes and utilities.

## Test Execution

Run the automated tests using Maven:

```bash
mvn clean test
```

## Reporting

Allure Reports will be used to generate test execution reports.

## Continuous Integration

GitHub Actions will be configured to:

- Execute automated tests on every push.
- Run the pipeline daily at midnight.
- Retain test execution results.

## Project Status

Initial repository setup completed. Framework development is in progress.

## Author

Zuzeka Leso