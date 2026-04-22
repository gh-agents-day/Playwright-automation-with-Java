# Module 05 — Run Tests and Generate Reports (VS Code Track)

> **Goal:** Execute the Playwright/Java test suites, view Maven Surefire reports, use the Report Analyzer Agent to triage failures, and use Playwright MCP for interactive testing.

---

## Step 05-A — Verify the Server is Running

```bash
mvn spring-boot:run
```

---

## Step 05-B — Run All Tests

```bash
mvn test
```

Maven runs all `*Tests.java` classes and writes results to `target/surefire-reports/`.

---

## Step 05-C — View Test Results in VS Code

### Option 1 — Test Explorer

Open the Test Explorer panel (`Ctrl+Shift+P` → "Testing: Focus on Test Explorer View").

- ✓ Green = passed
- ✗ Red = failed
- Click a failed test to see the full error message and stack trace.

### Option 2 — Surefire XML Reports

Open `target/surefire-reports/` in VS Code Explorer. Each XML file corresponds to one test class. You can also view the plain-text `.txt` files:

```
target/surefire-reports/com.roderunner.tests.PositiveTests.txt
target/surefire-reports/com.roderunner.tests.NegativeTests.txt
...
```

### Option 3 — Maven Console Summary

At the end of `mvn test`, Maven prints:

```
[INFO] Results:
[INFO]
[INFO] Tests run: 22, Failures: 0, Errors: 0, Skipped: 0
```

---

## Step 05-D — Run Tests via Playwright MCP (Interactive)

You can trigger test-like interactions directly from Copilot Chat (Agent mode):

1. Open Copilot Chat in **Agent mode**.
2. Make sure the game server is running at `http://localhost:8080`.
3. Send:

```
Using Playwright MCP:
1. Navigate to http://localhost:8080
2. Click the start button
3. Wait for the score to reach 5
4. Press Space (jump)
5. Screenshot the current state and describe what you see
```

---

## Step 05-E — Use the Report Analyzer Agent

If there are any failures:

```
Read the Surefire reports in target/surefire-reports/ 
and produce a prioritised failure report with P0/P1/P2/P3 classification 
and suggested fixes.
```

---

## Step 05-F — Run Tests with Headed Browser (Debug)

To see the browser UI during test execution (useful for debugging):

1. Open `BasePlaywrightTest.java`.
2. Change `setHeadless(true)` to `setHeadless(false)`:
   ```java
   browser = playwright.chromium().launch(
       new BrowserType.LaunchOptions().setHeadless(false)
   );
   ```
3. Re-run `mvn test`.

The Chromium browser window will open and you can watch each test execute.

> Remember to set it back to `true` for CI/CD runs.

---

## Step 05-G — Run Tests in Firefox

To switch browsers, open `BasePlaywrightTest.java` and change:

```java
// Chromium (default)
browser = playwright.chromium().launch(...);

// Firefox
browser = playwright.firefox().launch(...);

// WebKit (Safari engine)
browser = playwright.webkit().launch(...);
```

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `mvn test` runs all tests with 0 failures
- [ ] You have viewed Surefire reports in VS Code
- [ ] You have used Playwright MCP for interactive game exploration
- [ ] You have used the Report Analyzer Agent on at least one failure (or tried the agent on a passing suite)
- [ ] You understand how to switch between headed/headless and Chromium/Firefox/WebKit

---

**Congratulations!** You have completed the VS Code track of the Rode Runner Java Workshop.

---

**Explore Further:**
- Add screenshot assertions using `page.screenshot()`
- Add trace recording: `context.tracing().start(...)` in `BasePlaywrightTest`
- Run tests in parallel with JUnit 5's `@TestMethodOrder(MethodOrderer.OrderAnnotation.class)` and `@Execution(ExecutionMode.CONCURRENT)`
