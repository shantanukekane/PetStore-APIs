# 🐾 PetStore API Automation — RestAssured

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![RestAssured](https://img.shields.io/badge/RestAssured-6.0.0-43B02A?style=for-the-badge)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-FF6C37?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![ExtentReports](https://img.shields.io/badge/ExtentReports-5.1.2-blue?style=for-the-badge)
![Log4j](https://img.shields.io/badge/Log4j2-2.23.1-D22128?style=for-the-badge&logo=apache&logoColor=white)

---

## 📌 Project Overview

A comprehensive **REST API automation framework** for the industry-standard **PetStore API** using RestAssured and Java. This project automates the Pet, Store, and User modules with complete CRUD operations, response validation, JSON schema validation, and dynamic test data generation using Java Faker.

The PetStore API is one of the most widely recognised API testing references in the QA industry — making this project highly relevant for interviews and real-world scenarios.

---

## 🚀 Key Features

| Feature | Description |
|---|---|
| ✅ **Full CRUD Testing** | GET, POST, PUT, DELETE for Pet, Store & User modules |
| ✅ **JSON Schema Validation** | Validates API response structure |
| ✅ **Dynamic Test Data** | Java Faker for realistic random test data generation |
| ✅ **Response Assertions** | Body, status code, headers, and response time |
| ✅ **JSONPath Extraction** | Flexible JSON response parsing with Jayway |
| ✅ **Data Driven Testing** | Apache POI for Excel-based test data |
| ✅ **ExtentReports** | Interactive HTML test execution dashboard |
| ✅ **Log4j2 Logging** | Detailed execution logs per test step |
| ✅ **Maven Build** | CI-ready with Surefire plugin |

---

## 🧰 Tech Stack

| Tool / Technology | Version | Purpose |
|---|---|---|
| Java | 17+ | Core programming language |
| RestAssured | 6.0.0 | REST API test automation |
| TestNG | 7.11.0 | Test framework & execution |
| Apache Maven | 3.x | Build & dependency management |
| Gson | 2.13.2 | JSON serialization |
| JSONPath (Jayway) | 2.10.0 | JSON extraction |
| JSON Schema Validator | 2.2.14 | Response schema validation |
| Java Faker | 1.0.2 | Dynamic test data generation |
| Apache POI | 5.5.1 | Excel-based DDT |
| ExtentReports | 5.1.2 | HTML reporting |
| Log4j2 | 2.23.1 | Logging |

---

## 📁 Project Structure

```
PetStore-APIs/
├── src/
│   └── test/
│       └── java/
│           ├── base/           → Base test setup & configuration
│           ├── tests/          → Test classes per module
│           ├── payload/        → Request POJO & payload builders
│           └── utils/          → Helpers (Excel, Reporting, Logging)
├── testData/                   → Excel files for data driven tests
├── reports/                    → ExtentReports HTML output
├── logs/                       → Log4j2 execution logs
├── test-output/                → TestNG default output
├── testng.xml                  → TestNG suite configuration
└── pom.xml                     → Maven configuration
```

---

## 📦 Modules Covered

### 🐶 Pet Module
- Add a new pet to the store
- Update an existing pet
- Find pets by status (available, pending, sold)
- Find pet by ID
- Delete a pet

### 🛒 Store Module
- Get store inventory by status
- Place a new order
- Find purchase order by ID
- Delete purchase order

### 👤 User Module
- Create user
- Create users with list input
- Get user by username
- Update user
- Delete user
- User login & logout

---

## ⚙️ Prerequisites

- Java JDK 17 or higher
- Apache Maven 3.x
- Git

---

## 🏃 How to Run Tests

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/shantanukekane/PetStore-APIs.git
cd PetStore-APIs
```

### 2️⃣ Run All Tests
```bash
mvn clean test
```

### 3️⃣ Run Specific Suite
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

---

## 📊 Test Reports

After execution, HTML reports are generated in the `/reports` folder.

```
reports/index.html
```

Reports include:
- Pass / Fail / Skip summary
- Module-wise breakdown
- Full request and response logs
- Execution time per test

---

## 🌐 API Under Test

**Base URL:** `https://petstore.swagger.io/v2`

The Swagger PetStore is a live, publicly accessible REST API — one of the most widely used APIs for automation practice and interview demonstrations in the QA industry.

---

## 👨‍💻 Author

**Shantanu Nitin Kekane**
QA Engineer | Manual & Automation Testing | API Testing | Selenium | Docker | Cucumber

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://linkedin.com/in/shantanu-kekane)
[![GitHub](https://img.shields.io/badge/GitHub-121011?style=for-the-badge&logo=github&logoColor=white)](https://github.com/shantanukekane)
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:kekaneshantanu@gmail.com)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

> ⭐ If you found this project helpful, please consider giving it a star on GitHub!
