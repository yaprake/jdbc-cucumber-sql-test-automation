# JDBC Cucumber SQL Test Automation Project

## 📌 Project Overview
This project is developed to practice database test automation using JDBC and Cucumber BDD framework.

The project validates database records by executing SQL queries and verifying results with automated test scenarios.

---

## 🛠 Technologies Used
- Java
- JDBC
- Cucumber (BDD)
- TestNG
- MySQL
- Maven

---

## 🧪 Test Approach & Methods Used in Feature Files

The project follows **Behavior Driven Development (BDD)** approach using Cucumber.

### ✔ Gherkin Structure
Feature files are written using:
- Given
- When
- Then
- And

---

### ✔ Database Testing Methods Used

In the scenarios, the following database validation techniques are applied:

- JDBC database connection
- Executing SELECT queries
- ResultSet data extraction
- Data count validation
- Specific column value validation
- Range validation (e.g., amount between 100$ and 500$)
- Email format filtering (e.g., @hotmail.com count check)
- ID-based record verification
- Data comparison with expected values
- Assertion using TestNG

---

### ✔ Example Test Scenarios

- Verifying deposit amounts within a specific range
- Checking email count with specific domain
- Validating username existence
- Testing cron schedule name
- Updating user table and verifying changes

---

## 📂 Project Structure
src
├── main
└── test
├── java
│   ├── stepdefinitions
│   ├── runners
│   └── utilities
└── resources
└── features

## ▶ How to Run
Run the Runner class to execute test scenarios.

## 👩‍💻 Author
Yaprak Ersan
