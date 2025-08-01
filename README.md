Cucumber Selenium and Java Framework for Holiday Booking Flow

🚀 Table of Contents
Overview
Tech Stack
Prerequisites
Project Structure
Run Tests
Project Architecture
Reports & Logs

Overview
This project is a BDD-based automation framework built using Cucumber, Selenium WebDriver, and Java. It follows modular design principles to simplify test creation, maintenance, 
and execution via test runners like TestNG or JUnit

Tech Stack
Java 11+
Cucumber Java
Selenium WebDriver
TestNG (or JUnit)
Junit (for assertions) 
Maven dependency management

Prerequisites
Ensure the following are installed on your local machine:
Java JDK
Maven mvn -v
Git
Browser-specific drivers (e.g. ChromeDriver, GeckoDriver)
IDE support for Cucumber/Gherkin (IntelliJ, Eclipse plugins, etc.)

📁 Project Structure (Updated)

Project-Root/
├── src
│   ├── main/java
│   │   └── DriverManager
│   └── test/java
│       ├── pages/             # Page object classes
│       ├── stepdefinitions/   # Cucumber step definition classes
│       ├── hooks/             # Optional Hooks classes (@Before/@After)
│       └── runner/            # Package where your Test Runner lives
│           └── TestRunner.java
│   └── test/resources
│       └── features/          # `.feature` files written in Gherkin
├── pom.xml                    # Dependency & build configuration
├── .gitignore
└── README.md

Run Tests
Using Junit test

Project Architecture
Page Objects: Each web page has a Java class encapsulating UI elements and interactions.
Step Definitions: Glue code linking Gherkin steps to page actions.
Hooks: @Before and @After methods to manage driver setup and teardown.
Assertions: Use JUnit asserts for test verification

Reports & Logs
Reports are generated automatically post-test run.
Locate reports in:
target/cucumber-html-report/



