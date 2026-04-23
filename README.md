# 🚀 OrangeHRM Automation Suite

<div align="center">

**Complete Testing Solution | UI + API Automation**

[![Java](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.15%2B-green.svg)](https://www.selenium.dev/)
[![REST%20Assured](https://img.shields.io/badge/REST%20Assured-5.3%2B-lightgrey.svg)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.8%2B-red.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.9%2B-orange.svg)](https://maven.apache.org/)

</div>

---

## 📋 Table of Contents

* Overview
* Tech Stack
* UI Automation Framework
* API Automation Framework
* Getting Started
* Reporting

---

## 🎯 Overview

This repository contains two automation frameworks:

1. UI Automation (Selenium)
2. API Automation (REST Assured)

---

## 🛠️ Tech Stack

Languages: Java
UI: Selenium WebDriver, WebDriverManager
API: REST Assured, Hamcrest
Runner: TestNG
Build: Maven
Reporting: Extent Reports
Logging: Log4j
Data: Apache POI

---

## 🖥️ UI Automation Framework

### Project Structure

orangehrm-automation/
src/main/java/base/BaseTest.java
src/main/java/pages/LoginPage.java
src/main/java/pages/DashboardPage.java
src/main/java/pages/PIMPage.java
src/main/java/utilities/...
src/test/java/tests/LoginTest.java
src/test/java/tests/E2ETest.java
src/test/resources/config.properties
src/test/resources/testdata.xlsx
src/test/resources/testng.xml
reports/

---

### Setup

mvn clean install
mvn test

---

### Configuration

url=https://opensource-demo.orangehrmlive.com/
username=Admin
password=admin123
browser=chrome

---

### Test Coverage

Login → validate, login, verify
E2E → login → PIM → add employee

---

### Assertions

Element visibility
Page validation
URL validation

---

### Reporting

reports/report.html
screenshots on failure

---

### Retry

Retry count = 2

---

### Parallel

methods, thread-count=2

---

## 🔌 API Automation Framework

### Structure

src/test/java/api/tests/PostCRUDTest.java

---

### Base Details

Base URL: https://jsonplaceholder.typicode.com
Endpoint: /posts

---

### CRUD

POST → create
GET → read
PUT → update
PATCH → partial
DELETE → delete

---

### Validations

Status codes
Response body
Hamcrest assertions

---

### Notes

Mock API
No persistence
POST returns fake ID

---

### Run

mvn clean test
mvn test -Dtest=PostCRUDTest

---

## 🚀 Getting Started

git clone <repo>
cd project
mvn clean install

---

## 📊 Reporting

UI → Extent Reports
API → TestNG default

---

## 📈 Comparison

UI → full framework
API → learning setup

---

## 🤝 Contributing

Fork → Branch → Commit → Push → PR

---

## 📝 License

Educational use

---

## 🙏 Credits

OrangeHRM
JSONPlaceholder
Selenium
REST Assured

---

⭐ Star if useful
