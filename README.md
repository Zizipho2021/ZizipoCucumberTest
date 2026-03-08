# NDOSI Simplified Automation - Cucumber Test Framework

A comprehensive end-to-end test automation framework for the NDOSI Simplified Automation platform using Cucumber BDD, Selenium WebDriver, and TestNG.

## 🚀 Features

- **BDD Framework**: Cucumber with Gherkin syntax for readable test scenarios
- **Page Object Model**: Modular, reusable page objects with separated element locators
- **Sequential Test Execution**: Tests run in order (Registration → Login → Admin → Delete User)
- **Multi-Report Generation**: 
  - Cucumber HTML reports
  - Cucumber JSON reports
  - Extent Reports
  - TestNG reports
- **Dynamic Email Generation**: Auto-generates unique test emails with timestamp and UUID
- **Cross-Browser Support**: Chrome, Edge, Firefox via BrowserFactory
- **Parallel Execution Ready**: TestNG DataProvider configured for parallel scenarios

## 📋 Prerequisites

- Java JDK 21 or higher
- Maven 3.6+
- Chrome/Edge/Firefox browser installed
- Git (for version control)

## 🛠️ Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd MyCucumberTasl
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Configure Browser (Optional)
Edit `src/test/java/utils/BrowserFactory.java` to set your preferred browser:
- Chrome (default)
- Edge
- Firefox

## ▶️ Running Tests

### Run All Tests Sequentially
```bash
mvn test -Dsurefire.suiteXmlFiles=testng-sequential.xml
```

### Run Individual Feature Tests

#### Registration Tests Only
```bash
mvn test -Dtest=runners.RegistrationRunner
```

#### Login Tests Only
```bash
mvn test -Dtest=runners.LoginRunner
```

#### Admin Tests Only
```bash
mvn test -Dtest=runners.AdminRunner
```

#### Delete User Tests Only
```bash
mvn test -Dtest=runners.DeleteUserRunner
```

### Run All Features in One Report
```bash
mvn test -Dtest=runners.TestRunner
```

## 📊 Test Reports

After test execution, reports are generated in multiple formats:

### Cucumber HTML Reports (Per Runner)
- `Reports/cucumber-registration.html`
- `Reports/cucumber-login.html`
- `Reports/cucumber-admin.html`
- `Reports/cucumber-delete-user.html`

### Cucumber JSON Reports (Per Runner)
- `target/cucumber-registration.json`
- `target/cucumber-login.json`
- `target/cucumber-admin.json`
- `target/cucumber-delete-user.json`

### Consolidated Report (TestRunner)
- `Reports/cucumber-reports.html`
- `target/cucumber.json`

### Extent Reports
- `test-outputs/ZiziAutomationReport.html`

### TestNG Reports
- `target/surefire-reports/`

## 🗂️ Project Structure

```
MyCucumberTasl/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── org/example/
│   └── test/
│       ├── java/
│       │   ├── data/                    # Test data files
│       │   ├── elements/                # Page element locators
│       │   │   ├── AdminElements.java
│       │   │   ├── LoginElements.java
│       │   │   └── RegistrationElements.java
│       │   ├── pages/                   # Page Object classes
│       │   │   ├── AdminPage.java
│       │   │   ├── LoginPage.java
│       │   │   └── RegistrationPage.java
│       │   ├── runners/                 # TestNG runners
│       │   │   ├── TestRunner.java
│       │   │   ├── RegistrationRunner.java
│       │   │   ├── LoginRunner.java
│       │   │   ├── AdminRunner.java
│       │   │   └── DeleteUserRunner.java
│       │   ├── stepDefinitions/         # Cucumber step definitions
│       │   │   ├── RegistrationStepDefinitions.java
│       │   │   ├── LoginSteps.java
│       │   │   ├── AdminSteps.java
│       │   │   └── Hooks.java
│       │   └── utils/                   # Utility classes
│       │       ├── Base.java
│       │       ├── BrowserFactory.java
│       │       ├── EmailGenerator.java
│       │       ├── EmailStorage.java
│       │       ├── ExtentReportManager.java
│       │       ├── Listener.java
│       │       └── ScenarioContext.java
│       └── resources/
│           └── features/                # Gherkin feature files
│               ├── registration.feature
│               ├── login.feature
│               ├── admin.feature
│               └── deleteUser.feature
├── Reports/                             # HTML test reports
├── target/                              # Build output & JSON reports
├── test-outputs/                        # Extent reports
├── pom.xml                              # Maven configuration
├── testng-sequential.xml                # TestNG suite configuration
└── testng-registration-only.xml        # Single feature suite
```

## 🧪 Test Scenarios

### Registration Feature
- User registration with auto-generated unique email
- Form validation
- Group selection
- Success alert verification

### Login Feature
- Admin login
- User authentication
- Dashboard navigation
- Welcome message verification

### Admin Feature
- Admin panel access
- User management
- Role assignment
- Search functionality

### Delete User Feature
- User deletion from admin panel
- Confirmation handling

## 🔧 Configuration Files

### TestNG Suite Configuration
- `testng-sequential.xml` - Runs all features sequentially via TestRunner
- `testng-registration-only.xml` - Registration feature only

### Maven POM
- Selenium 4.40.0
- Cucumber 7.34.2
- TestNG 7.11.0
- Extent Reports 5.1.1

## 📝 Key Features

### Email Generation
Unique emails are auto-generated with pattern:
```
testuser_YYYYMMDD_HHMMSS_UUID@testuser.com
```
Stored in: `target/generated_emails.json`

### Flexible Welcome Text Verification
Admin welcome text verification accommodates any admin name using multiple detection strategies.

### Reusable Element Locators
Elements are defined in separate `*Elements.java` classes for better maintainability and reusability.

### Sequential Execution
Tests run in a specific order to maintain data consistency:
1. Registration (creates test user)
2. Login (authenticates admin)
3. Admin (manages users)
4. Delete User (cleanup)

## 🐛 Troubleshooting

### Browser Driver Issues
If you encounter WebDriver issues:
1. Ensure your browser is up to date
2. Selenium Manager auto-downloads drivers
3. Check browser version compatibility

### Report Not Generated
1. Ensure tests complete execution
2. Check `target/` and `Reports/` directories exist
3. Verify write permissions

### Element Not Found
1. Check if page loaded completely
2. Verify element locators in `*Elements.java`
3. Increase wait times if needed

## 📚 Documentation

- [Implementation Summary](IMPLEMENTATION_SUMMARY.md)
- [Quick Reference Guide](QUICK_REFERENCE.md)
- [Login Page Setup](LOGINPAGE_SETUP.md)
- [Password JSON Storage](PASSWORD_JSON_STORAGE.md)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👥 Authors

- **Your Name** - Initial work

## 🙏 Acknowledgments

- NDOSI Simplified Automation platform team
- Cucumber BDD framework
- Selenium WebDriver community
- Extent Reports

---

**Application Under Test**: https://ndosisimplifiedautomation.vercel.app/

**Test Environment**: Production

**Last Updated**: March 8, 2026

