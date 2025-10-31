# CryptoNews-Automation
Automation of end-to-end smoke tests for the CryptoNews website using Selenium WebDriver, TestNG, and Maven
# CryptoNews Selenium Automation Project

## Overview
This project automates end-to-end smoke tests for the CryptoNews website.  
It demonstrates the use of **Selenium WebDriver**, **TestNG**, and **Maven** to perform UI validations such as verifying the main article title and content display.

---

## Tech Stack
- **Java 17**  
- **Selenium WebDriver 4.25.0**  
- **TestNG 7.11.0**  
- **Maven 3.8+**  
- **ExtentReports 5.1.2** (optional for reporting)  
- **WebDriverManager 6.3.2**  

---

## Project Structure
cryptonewsproject/
├── pom.xml
├── README.md
├── src/
│ ├── main/java/cryptonews/AbstractClass
│ │ └── AbstractClass.java
│ ├── main/java/cryptonews/PageObjectModel
│ │ └── ArticlePage.java
│ └── test/java/Tests
│ ├── TC01_verify_main_article_Title_and_contents.java
│ └── TC02_verify_main_article_content.java
├── testng.xml / smoke.xml
├── reports/ ← (screenshots & ExtentReports output)


---

## Prerequisites
1. **Java 17** installed and added to `PATH`.  
2. **Maven** installed and added to `PATH`.  
3. **Chrome or Firefox browser** installed (based on your configuration).  
4. Internet connection for accessing the CryptoNews website.  

---

---

## Test Cases Covered
1. **TC01_verify_main_article_Title_and_contents** – Verify main article title is displayed.  
2. **TC02_verify_main_article_content** – Verify main article content is displayed.  
3. **TC03_verify_header_links** – Verify all header links are valid and respond with HTTP status 200.

---

## How to Run
1. Clone or download the project folder.  
2. Open terminal/cmd and navigate to the project folder:  
3. Run Maven tests:  

```bash
mvn clean test -DsuiteXmlFile=smoke.xml

4. Test reports (ExtentReports HTML) will be generated in `target/` folder.

---

## Sample Test Output

**Console Output Example:**

TC01 Starting test: Verify Main Article Title
Test passed: Main article title is displayed successfully

TC02 Starting test: Verify Main Article Content
Test passed: Article content is displayed successfully

TC03 Starting test: Verify Header Links
https://cryptonews.com/ -> OK
https://cryptonews.com/news -> OK
https://cryptonews.com/about -> Broken
https://cryptonews.com/contact -> OK
Some header links are broken! (TestNG SoftAssert summary)

Tests run: 3, Failures: 0, Errors: 0, Skipped: 0


**ExtentReports HTML Report Example:**

- Each test has its own section (Main Article Title, Content, Header Links)  
- Passed tests are marked in green  
- Failed/soft-failed validations are highlighted in red  
- Broken links are clearly listed for review  

TC01_verify_main_article_Title_and_contents : PASS
TC02_verify_main_article_content : PASS
TC03_verify_header_links : FAIL (Broken links: https://cryptonews.com/about)


Using `SoftAssert` ensures all header links are checked, and the report provides a summary of broken links without stopping the test execution.


Test reports and screenshots will be available under:
/target/surefire-reports or the /reports folder
