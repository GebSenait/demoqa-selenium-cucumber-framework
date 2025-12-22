# DemoQA Test Automation Framework

Enterprise-grade test automation framework for DemoQA Login and Registration features using Selenium WebDriver, Cucumber BDD, Maven, and TestNG.

## Introduction

This project is a comprehensive test automation framework designed to automate testing of the DemoQA application's authentication workflows, including Login and Registration functionality. The framework follows industry best practices with a Page Object Model (POM) architecture, Behavior-Driven Development (BDD) approach using Cucumber, and integrates seamlessly with CI/CD pipelines.

The framework provides complete test coverage for:
- **Login Feature**: Valid/invalid login scenarios, field validations, error message verification, and logout functionality
- **Registration Feature**: Successful registration, mandatory field validations, email format validation, password rules, and duplicate user handling

### Technology Stack

- **Java 11** - Core programming language
- **Selenium WebDriver 4.15.0** - Browser automation
- **Cucumber BDD 7.14.0** - Behavior-driven development with Gherkin syntax
- **TestNG 7.8.0** - Test execution and reporting
- **Maven** - Build automation and dependency management
- **WebDriverManager 5.6.2** - Automatic driver management

---

## 🏗️ Project Structure

```
automation-demoqa/
├── .github/
│   └── workflows/
│       └── ci.yml                    # GitHub Actions CI workflow
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── demoqa/
│       │           ├── base/
│       │           │   └── TestBase.java
│       │           ├── hooks/
│       │           │   └── TestHooks.java
│       │           ├── pages/
│       │           │   ├── LoginPage.java
│       │           │   ├── RegistrationPage.java
│       │           │   └── ProfilePage.java
│       │           ├── runners/
│       │           │   └── TestRunner.java
│       │           ├── steps/
│       │           │   ├── LoginSteps.java
│       │           │   └── RegistrationSteps.java
│       │           └── utils/
│       │               ├── ConfigReader.java
│       │               └── ScreenshotUtils.java
│       └── resources/
│           ├── config.properties
│           └── features/
│               ├── Login.feature
│               └── Registration.feature
├── pom.xml                           # Maven project configuration
├── testng.xml                        # TestNG suite configuration
└── README.md                         # Project documentation
```

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 11** or higher
- **Maven 3.6+**
- **Chrome Browser** (or Firefox/Edge - configurable)
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code recommended)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd demoqa-selenium-cucumber-framework
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Verify dependencies**
   ```bash
   mvn dependency:tree
   ```

### Configuration

Edit `src/test/resources/config.properties` to customize:
- Browser type (chrome, firefox, edge)
- Application URLs
- Wait timeouts
- Screenshot settings

```properties
# Browser Configuration
browser=chrome
headless=false
implicit.wait=10
explicit.wait=20

# Application URLs
login.url=https://demoqa.com/login
register.url=https://demoqa.com/register
```

---

## 🧪 Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Feature

```bash
mvn test -Dcucumber.filter.tags="@Login"
mvn test -Dcucumber.filter.tags="@Registration"
```

### Run via TestNG XML

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run from IDE

- Right-click on `TestRunner.java` → Run As → TestNG Test
- Or run individual feature files with Cucumber plugin

---

## 📊 Test Scenarios

### Login Feature (9 Scenarios)
- ✅ Valid login with correct credentials
- ❌ Invalid login with incorrect username
- ❌ Invalid login with incorrect password
- ❌ Invalid login with both incorrect credentials
- ❌ Login attempt with empty username field
- ❌ Login attempt with empty password field
- ❌ Login attempt with both fields empty
- ✅ Successful logout after login
- ✅ Navigation to registration page

### Registration Feature (10 Scenarios)
- ✅ Successful registration with valid data
- ❌ Registration with empty first name
- ❌ Registration with empty last name
- ❌ Registration with empty username
- ❌ Registration with empty password
- ❌ Registration with all fields empty
- ❌ Registration with invalid email format
- ❌ Registration with weak password
- ❌ Registration with duplicate username
- ✅ Navigation to login page

**Total: 19 Test Scenarios**

---

## 📈 Test Reports

After test execution, reports are generated in:

- **HTML Report**: `test-output/cucumber-reports/cucumber-html-report.html`
- **JSON Report**: `test-output/cucumber-reports/cucumber.json`
- **XML Report**: `test-output/cucumber-reports/cucumber.xml`
- **Screenshots**: `screenshots/` (on test failures)

Open the HTML report in a browser to view detailed test results.

---

## 🔄 CI/CD Integration

The framework includes GitHub Actions workflow (`.github/workflows/ci.yml`) that:

- ✅ Triggers on push and pull requests
- ✅ Sets up Java and Maven environment
- ✅ Runs test suite automatically
- ✅ Publishes test results
- ✅ Uploads test reports and screenshots as artifacts
- ✅ Generates execution summary

### Viewing CI Results

1. Navigate to **Actions** tab in GitHub repository
2. Select the workflow run
3. View test execution logs and artifacts
4. Download test reports and screenshots

---

## 🛠️ Framework Features

### ✅ Page Object Model (POM)
- Encapsulates page elements and actions
- Reduces code duplication
- Improves maintainability

### ✅ BDD with Cucumber
- Human-readable Gherkin scenarios
- Collaboration between technical and non-technical stakeholders
- Living documentation

### ✅ Configuration Management
- Centralized configuration via `config.properties`
- Environment-specific settings support
- No hard-coded values

### ✅ Screenshot on Failure
- Automatic screenshot capture on test failures
- Embedded in Cucumber reports
- Saved to file system for analysis

### ✅ Parallel Execution
- TestNG parallel execution support
- Configurable thread count
- Faster test execution

### ✅ WebDriver Management
- Automatic driver download via WebDriverManager
- No manual driver setup required
- Supports Chrome, Firefox, and Edge

---

## 🔧 Troubleshooting

### Common Issues

1. **Driver Issues**
   - WebDriverManager handles driver downloads automatically
   - Ensure stable internet connection on first run

2. **Test Failures**
   - Check application URLs in `config.properties`
   - Verify network connectivity
   - Review screenshots in `screenshots/` directory

3. **Timeout Issues**
   - Adjust wait times in `config.properties`
   - Increase `implicit.wait` or `explicit.wait` values

4. **Build Failures**
   - Run `mvn clean install` to refresh dependencies
   - Verify Java version (Java 11+ required)

---

## 📝 Code Examples

### Page Object Example

```java
public class LoginPage {
    @FindBy(id = "userName")
    private WebElement usernameField;
    
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
```

### Step Definition Example

```java
@When("I enter username {string} and password {string}")
public void iEnterUsernameAndPassword(String username, String password) {
    loginPage.enterUsername(username);
    loginPage.enterPassword(password);
}
```

### Feature File Example

```gherkin
Scenario: Valid login with correct credentials
  When I enter username "testuser" and password "Test@12345"
  And I click on the login button
  Then I should be successfully logged in
```

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request
