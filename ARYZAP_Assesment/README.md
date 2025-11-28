**Project Overview**
- **Description:** Automated UI tests for the ARYZAP signup and basic video-play flows using Selenium WebDriver, Cucumber, and TestNG.
- **Language / Tools:** Java, Maven, Selenium, Cucumber, TestNG, WebDriverManager.

**Repository Structure**
- **`pom.xml`**: Maven configuration and dependencies.
- **`testng.xml`**: TestNG suite configuration.
- **`src/main/java/Utilities/BaseClass.java`**: WebDriver setup/tear-down and new explicit-wait helpers (`waitForClickable`, `waitForVisible`, `waitForPresence`).
- **`src/main/java/ARYZAP_Pages/SignupPageClass.java`**: Page object for signup and video-play flows (uses `BaseClass` wait helpers).
- **`src/test/java/ARYZAP_StepDefs/SignupPageStepdef.java`**: Cucumber step definitions that call the page methods.
- **`src/test/resources/Features/SignUp.feature`**: Cucumber feature file(s).

**What I changed (important)**
- **Removed** direct `Thread.sleep(...)` usage and replaced them with explicit waits.
- **Added** reusable wait helpers in `BaseClass` to wait until elements appear/clickable/present.
- **Kept** JS-click fallbacks for elements that may be covered or not interactable.

**Prerequisites (Windows / PowerShell)**
- **Java JDK** 11 or later installed and `JAVA_HOME` set.
- **Maven** installed and on `PATH`.
- **Google Chrome** installed (or update `BaseClass` to use Edge if preferred).

**Run Tests (quick)**
Open PowerShell and run from project root:

```powershell
cd 'd:\Test On Test\ARYZAP_Assesment'
mvn clean test
```

Notes:
- `mvn clean test` will use the configuration in `pom.xml` and `testng.xml` to execute the suite.
- If you want to run a specific TestNG suite or Cucumber tag, adjust Maven command-line properties or the suite XML.

**How waits are implemented**
- Use `BaseClass.waitForClickable(By locator, seconds)` to wait until an element is clickable and then interact with it.
- Use `BaseClass.waitForVisible(By locator, seconds)` to wait until an element is visible.
- Use `BaseClass.waitForPresence(By locator, seconds)` to wait for element presence in DOM regardless of visibility.
- Increase timeouts (e.g., use `20` or `30`) for slow pages or CI environments.

**Troubleshooting / Tips**
- If a click still fails because an element is covered by an overlay, add a wait for that overlay to disappear or keep the JS-click fallback.
- If the browser driver fails to start, ensure Chrome is installed and compatible with the chromedriver managed by `WebDriverManager`.
- To run headless, modify `BaseClass` ChromeOptions to include `--headless=new` (or `--headless` depending on Chrome version).
- To debug interactively, run the test with the browser visible and increase waits:

```powershell
mvn -DskipTests=false test -Dwebdriver.wait=30
```

(If you want, I can add a small Maven profile or system-property-controlled timeout to wire `webdriver.wait` into `BaseClass`.)

**Next suggested actions**
- Run the test suite and share failing stack traces if any tests still fail.
- If flakiness persists, identify the failing interactions and update the locator or add targeted waits.
- Add logging or screenshots on failure to aid debugging (can integrate via TestNG listeners).

**Contact / Notes**
- I updated waits and removed `Thread.sleep` usage in `SignupPageClass.java` and `SignupPageStepdef.java`.
- Tell me if you want me to run the tests here and report results, or adjust specific timeouts/locators.
