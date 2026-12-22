# PMP Automation

## Overview
**PMP Automation** is a Selenium WebDriver + TestNG based automation framework for the **Partner Management Portal (PMP)**.  
It automates flows such as partner/policy creation, edit, approve, publish, and deactivate — reducing manual effort and ensuring consistency.

---

## Tech Stack
- Java 21+
- Selenium WebDriver
- TestNG
- Maven (build management)
- Log4j (logging)
- TestNg Reports (HTML reports)
- ChromeDriver

---

## Build & Run
1. Build jar:  
   ```bash
   mvn clean install
   ```
2. Place the generated **jar** with `src/main/resources` in one folder
3. Run jar with VM args:  
   ```bash
   java -jar pmp-automation.jar -Dpath.config=\src\main\resources -Denv.user=<username>
   ```
4. Ensure `chromedriver` is available inside a folder named **chromedriver**

---

## Configurations

### Config.properties
- `langcode:eng` → Admin login page language (ENG/HIN/FRA etc.)

### kernel-properties
- Update client secrets and DB passwords
- Add required partner credentials and roles
- Scenario execution:
  - `pmpscenariosToExecute:""` → run all scenarios
  - `pmpscenariosToExecute:"BL,CT"` → exclude BL and CT tagged test cases
- Run mode:
  - `"headless":"yes"` → run in headless mode
  - `"headless":"no"` → run with browser UI

#### Wait times
All configurable wait times are set, in whole seconds, in `src/main/resources/config/Kernel.properties`.

| Property | Default | Used for |
|---|---|---|
| `explicitWaitTimeout` | `30` | Normal wait for an element, list or page to load |
| `shortWaitTimeout` | `30` | Quick check for something that should appear soon, such as a popup or the outcome of a click |
| `absenceCheckTimeout` | `3` | Quick check for something that may legitimately not be there |
| `elementLookupTimeout` | `30` | How long each element lookup retries before it counts as not found |
| `dropdownRetryTimeout` | `30` | How long the policy group search waits before reopening the dropdown once |

- For a slow or large environment, increase `explicitWaitTimeout` (for example, to `600`) and change it back afterwards.
- Keep `absenceCheckTimeout` small. These checks can wait the full time when the element is not there, which makes the run longer.
- All five properties are required. The run fails with an error naming the property if one is missing or is not a whole number.
- In page classes, use the wait methods in `BasePage` (`waitTime()`, `shortWaitTime()`, `absenceCheckTime()`, `dropdownRetryTime()`, `explicitWait()`) instead of hard-coding a duration.

### TestNG
- Run specific or all scenarios by updating `testng.xml`

---

## Execution Results & Logs
- Logs: `\logs\AutomationLogs.log`
- TestNG report: `\test-output\emailable-report.html`
- Extent Report: `\pmptest\Reports`

---

## License
This project is licensed under the terms of [Mozilla Public License 2.0](../LICENSE).
