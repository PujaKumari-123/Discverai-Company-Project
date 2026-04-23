# OrangeHRM Automation Framework
 
UI automation framework built using Selenium WebDriver with Java.  

Implements Page Object Model, TestNG execution, reporting, logging, retry logic, and data-driven testing.
 
---
 
## Tech Stack
 
- Java

- Selenium WebDriver

- TestNG

- Maven

- Extent Reports

- Log4j

- Apache POI

- WebDriverManager
 
---
 
## Project Structure
 
orangehrm-automation/
 
src/main/java/

- base/

  - BaseTest.java

- pages/

  - LoginPage.java

  - DashboardPage.java

  - PIMPage.java

- utilities/

  - DriverFactory.java

  - ConfigReader.java

  - WaitUtils.java

  - ScreenshotUtil.java

  - ExtentManager.java

  - RetryAnalyzer.java

  - TestListener.java

  - ExcelUtil.java

  - DataProviders.java
 
src/test/java/

- tests/

  - LoginTest.java

  - E2ETest.java
 
src/test/resources/

- config.properties

- testdata.xlsx

- log4j2.xml

- testng.xml
 
reports/

pom.xml

README.md
 
---
 
## Setup
 
Prerequisites:

- Java installed

- Maven installed

- Chrome browser installed
 
Install dependencies:

mvn clean install
 
Run tests:

mvn test
 
OR run:

testng.xml
 
---
 
## Configuration
 
File: src/test/resources/config.properties
 
url=https://opensource-demo.orangehrmlive.com/

username=Admin

password=admin123

browser=chrome
 
---
 
## Test Data
 
File: src/test/resources/testdata.xlsx  

Sheet: login
 
username | password  

Admin    | admin123  
 
---
 
## Test Coverage
 
Login:

- Validate login elements

- Perform login

- Verify dashboard
 
End-to-End:

- Login

- Navigate to PIM

- Add employee

- Verify creation
 
---
 
## Assertions
 
- Element visibility

- Page validation

- URL validation

- Login verification
 
---
 
## Reporting
 
reports/report.html  

reports/<testname>.png
 
---
 
## Retry
 
- Retry count: 2

- Implemented using TestNG retry analyzer
 
---
 
## Logging
 
- Console logging enabled
 
---
 
## Parallel Execution
 
Configured in testng.xml:

parallel="methods"

thread-count="2"
 
---
 
## Framework Design
 
- Page Object Model

- Utility-based structure

- Config-driven execution
OrangeHRM
 
