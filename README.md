# NebTrackApp
This repository contains automated tests for validating the **Tracking Info API** and ensuring the data is correctly displayed in the UI.  
The automation uses **Selenium + TestNG + RestAssured**.

1. API Validation (RestAssured)
- Verify API status code
- Validate response body fields

2. UI Validation (Selenium)
- Verify data displayed in UI matches API response
- Validate form fields and error messages

3. End-to-End Data Consistency
- Fetch data from API
- Validate the same data appears correctly on UI

TechStack
- Java 17
- Selenium WebDriver
- TestNG
- RestAssured
- Maven
- ExtentReports - Test Reporting
- Jacoco - Code Coverage
  

