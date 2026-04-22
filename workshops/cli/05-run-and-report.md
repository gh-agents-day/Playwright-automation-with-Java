# Module 05 — Run Tests and Generate Reports (Copilot CLI Track)

> **Goal:** Execute the full Playwright/Java test suite, parse Maven Surefire reports with Copilot CLI, triage failures, and generate a final QA summary — all from the terminal.

---

## Step 05-A — Verify the Server is Running

```bash
# In a dedicated terminal
mvn spring-boot:run
```

---

## Step 05-B — Run All Tests

```bash
mvn test
```

---

## Step 05-C — View Results in the Terminal

Maven prints a summary at the end:

```
[INFO] Tests run: N, Failures: 0, Errors: 0, Skipped: 0
```

For per-class details:

```bash
ls target/surefire-reports/*.txt
cat target/surefire-reports/com.roderunner.tests.PositiveTests.txt
```

---

## Step 05-D — Analyze Results with Copilot CLI

Use `/agent` to choose the `Rode Runner Report Analyzer Agent`.:

### Summarize all results at once:

```bash
cat target/surefire-reports/*.txt Summarize these Surefire test results. Show: class name, tests run, failures, errors, and list any failed test names.
```

### Prioritize failures (P0/P1/P2/P3):

```bash
@target/surefire-reports/ Classify each test failure by severity: P0=critical/game-breaking, P1=core mechanic broken, P2=feature regression, P3=cosmetic. Format as a prioritized table.
```

### Get fix suggestions:

```bash
@target/surefire-reports/com.roderunner.tests.AgentGeneratedTests.txt "For each failing test, suggest a specific fix. Reference the GamePage.java API in your suggestions."
```

---

## Step 05-E — Generate a Full QA Report

```bash
@target/surefire-reports/com.roderunner.tests.PositiveTests.txt
@target/surefire-reports/com.roderunner.tests.NegativeTests.txt
@target/surefire-reports/com.roderunner.tests.EdgeCaseTests.txt
@target/surefire-reports/com.roderunner.tests.AgentGeneratedTests.java

"Produce a final QA report with:
1. Executive summary (1 paragraph)
2. Test run statistics table
3. Prioritized failure list (P0-P3)
4. Top 3 recommended fixes
5. Coverage gaps to address
Format as Markdown." > qa-report.md
```

```bash
cat qa-report.md
```

---

## Step 05-F — Run a Single Test Class

```bash
mvn test -Dtest=NegativeTests
```

```bash
@target/surefire-reports/com.roderunner.tests.NegativeTests.txt "Summarize the NegativeTests results."
```

---

## Step 05-G — Run Tests with Headed Browser

To visually debug failures, enable headed mode. Edit `BasePlaywrightTest.java`:

```bash
copilot
```

```
@src/test/java/com/roderunner/tests/BasePlaywrightTest.java
Show me how to change the browser to run in headed (non-headless) mode 
for debugging, and how to slow down execution with slowMo.
```

Apply the suggested change, then run:

```bash
mvn test -Dtest=AgentGeneratedTests
```

---

## Step 05-H — Investigate a Flaky Test

If a test fails intermittently, ask Copilot CLI for help:

```bash
"A Playwright Java test sometimes fails with a timeout on waitForFunction. The test calls game.waitForScore(10). What are the common causes and fixes for flaky timeout tests in Playwright Java?"
```

---

## Step 05-I — Create a CI-Ready Run Script

Ask Copilot CLI to write a CI script:

```bash
"Write a bash script named run-tests.sh that: starts the Spring Boot server in the background, waits for port 8080 to be ready, runs mvn test, captures the exit code, stops the server, and exits with the test exit code."
```

Save the output:

```bash
"Write a bash script named run-tests.sh that starts mvn spring-boot:run in background, waits for http://localhost:8080, runs mvn test, then kills the server and exits with the test result code." > run-tests.sh
chmod +x run-tests.sh
```

---

## Checkpoint ✅

Before completing the workshop, confirm:

- [ ] `mvn test` ran all tests with 0 failures
- [ ] You used `copilot -sp` to summarize Surefire reports
- [ ] You generated `qa-report.md` with a full QA summary
- [ ] You understand how to use headed mode for debugging
- [ ] You created a CI-ready run script

---

**Congratulations!** You have completed the Copilot CLI track of the Rode Runner Java Workshop.

---

## Further Exploration with Copilot CLI

```bash
# Ask for CI/CD integration advice
copilot -p "How do I integrate these Playwright Java tests into a GitHub Actions CI pipeline? Show a complete workflow YAML."

# Ask for parallel test execution
copilot -p "How do I configure JUnit 5 to run Playwright Java tests in parallel? Show the required Maven Surefire config and annotations."

# Ask for trace/screenshot setup
copilot -p "How do I configure Playwright Java to capture screenshots and traces on test failure? Show changes to BasePlaywrightTest.java."
```
