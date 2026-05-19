# Selenium Page Object Model Framework

A clean implementation of the **Page Object Model (POM)** design pattern using Selenium WebDriver and TestNG — the most widely adopted architecture in enterprise QA automation.

## Tech Stack
| Tool | Purpose |
|------|---------|
| Java | Core language |
| Selenium WebDriver | Browser automation |
| TestNG | Test runner with listeners |
| Maven | Build & dependency management |

## Project Structure
```
src/
├── main/java/com/bit/
│   ├── support/
│   │   ├── HomePage.java           # Home page actions & locators
│   │   ├── WomenPage.java          # Women's category page
│   │   ├── MenPage.java            # Men's category page
│   │   ├── TShirtPage.java         # T-Shirt product page
│   │   ├── ShoesPage.java          # Shoes product page
│   │   ├── ProductDetailsPage.java # Product detail view
│   │   └── CheckOutPage.java       # Cart & checkout flow
│   └── Util/Util.java              # Reusable WebDriver helpers
└── test/java/com/
    ├── bit/test/
    │   ├── BaseTest.java           # WebDriver lifecycle
    │   └── SmokeTest.java          # Smoke test suite
    └── testng/
        ├── IntegrationTest.java    # End-to-end flows
        ├── RegreesionTest.java     # Full regression suite
        ├── AdvanceTestng.java      # Advanced TestNG features
        └── BaseListner.java        # Custom TestNG listener
```

## Running Tests
```bash
# Full suite
mvn clean test

# Parameterized run
mvn clean test -Dsurefire.suiteXmlFiles=parameter.xml
```

## Why POM Matters
Each page class owns its own locators and actions. If a UI element changes, you update **one file** — not 20 test cases. This is the pattern required at enterprise QA teams.

## Skills Demonstrated
- Page Object Model across a full e-commerce flow
- Integration, regression, and smoke test separation
- Custom TestNG listeners for pass/fail reporting
- Reusable utility layer (`Util.java`)
