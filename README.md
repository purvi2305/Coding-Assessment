# Flipkart UI Automation Framework

A Maven-based Java + Selenium WebDriver + TestNG framework using Page Object Model.

## Included test classes

- `HomePageTests`: verifies that the homepage loads.
- `SearchTests`: searches for an iPhone, opens the first result in a new tab, validates product details, adds it to the cart and verifies the cart.
- `ProductTests`: independently validates product details from search results.
- `CartTests`: independently validates adding a product to the cart.

Each test class contains one `@Test` method. There are no `@BeforeMethod` or `@AfterMethod` annotations. Each test method explicitly calls `setUp()` and invokes `tearDown()` in `finally`.

## Technology and Java style

- Java 17
- Selenium 4.27.0
- TestNG 7.10.2
- Maven
- Page Object Model
- Conventional Java syntax: no lambda expressions, streams, method references, `var`, or `String.isBlank()`.

This is not Java 7 compatible. Selenium 4.27 requires a modern Java runtime.

## Project structure

- `src/main/java`: page objects, driver factory, configuration and shared page methods.
- `src/main/resources/config.properties`: browser and timeout settings.
- `src/test/java`: base test and test classes.
- `src/test/resources/testng.xml`: TestNG suite.

## Configuration

The supplied `src/main/resources/config.properties` contains:

```properties
base.url=https://www.flipkart.com/
browser=chrome
headless=false
explicit.wait=15
page.load.timeout=45
```

`ConfigReader` supports both `getProperty()` and `getIntProperty()`. It reports a clear error if the resource or a required property is missing.

`BasePage` includes `isPresent()` (DOM presence), `isDisplayed()` (visibility), explicit waits, text retrieval and first-visible-element handling.

## Run all tests

From the extracted project root (the folder containing `pom.xml`):

```bash
mvn clean test
```

Optional browser overrides:

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dheadless=true
```

Prerequisites:
- JDK 17 configured as the IntelliJ Project SDK.
- Maven or IntelliJ Maven integration.
- Chrome installed for the default configuration.
- Internet access for Maven dependencies and the target site.

Selenium Manager attempts to resolve the browser driver automatically.

## Test lifecycle

Each test method follows this pattern:
1. `setUp()` creates the browser and opens the base URL.
2. Test actions and assertions execute.
3. A screenshot is attempted if the test fails.
4. `tearDown()` quits the entire WebDriver session in `finally`, closing all tabs.

## Output

- TestNG/Surefire reports: `target/surefire-reports/`
- Failure screenshots: `target/screenshots/`

## Live-site limitations

Flipkart can change its DOM, product listings, cart behavior and security prompts. The product-title CSS selector supplied for this project and the other page locators are candidate selectors; verify them against the current live DOM if a test fails.

The product tab helper expects the product link to open a second browser tab. If the live site changes to same-tab navigation, update the tab-switching method accordingly.

The cart test adds an item but does not place an order or make a payment. Do not bypass CAPTCHA, OTP, login challenges or other production security controls.

## SLF4J note

If an SLF4J "StaticLoggerBinder" warning appears, it is a logging-provider warning and is separate from browser configuration and test assertions. It does not, by itself, prevent Selenium tests from running.
