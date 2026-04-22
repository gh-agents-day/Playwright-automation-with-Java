# Module 04 — Generate Test Suites (Copilot CLI Track)

> **Goal:** Use **GitHub Copilot CLI** to convert your scenario document into runnable Playwright/Java test methods, write them to file, compile, and run — all from the terminal.

---

## Step 04-A — Understand the Target Layout

The test classes already exist. You will add agent-generated tests to `AgentGeneratedTests.java`:

```
src/test/java/com/roderunner/tests/
├── BasePlaywrightTest.java     ← DO NOT MODIFY
├── helpers/GamePage.java       ← DO NOT MODIFY
├── PositiveTests.java          ← Can extend
├── NegativeTests.java          ← Can extend
├── EdgeCaseTests.java          ← Can extend
└── AgentGeneratedTests.java    ← ADD TESTS HERE
```

---

## Step 04-B — Generate Java Tests from Scenarios

Start an interactive session:

```bash
copilot
```
Use `/agent` to choose the `Rode Runner Test Generator Agent`, then paste:

```
@scenarios.md
@src/test/java/com/roderunner/tests/helpers/GamePage.java
@src/test/java/com/roderunner/tests/BasePlaywrightTest.java
@src/test/java/com/roderunner/tests/AgentGeneratedTests.java

Convert my scenario document into Java test methods for AgentGeneratedTests.java.

Rules:
- Package: com.roderunner.tests
- Extend BasePlaywrightTest (do NOT add @BeforeEach — it's in BasePlaywrightTest)
- Use @Test and @DisplayName("AGENT-XX | description")
- Use GamePage methods: game.clickStart(), game.clickReplay(), game.pressJump(), 
  game.pressDuck(ms), game.forceGameOver(), game.waitForScore(n), 
  game.getState(), game.getLives(), game.getScore()
- Use assertThat(locator).isVisible() and assertThat(value).isEqualTo()  
- Use waitForFunction() NOT waitForTimeout() for state assertions
- When calling waitForFunction() with options but no JS arg, pass null as the second parameter:
  `page.waitForFunction("() => expr", null, new Page.WaitForFunctionOptions().setTimeout(2000))`
- For checking dynamic game objects (obstacles, coins), poll with waitForFunction() instead of
  a point-in-time assertion — objects may despawn between frames
- Do NOT call game.goto_() — it runs automatically in @BeforeEach

Generate 5 new test methods. Return complete, compilable Java code only in src/test/java/com/roderunner/tests/AgentGeneratedTests.java.

```

---

## Step 04-C — Non-Interactive Test Generation (optional)

You can also generate tests non-interactively and pipe the output to a file:

```bash
copilot -sp "@src/test/java/com/roderunner/tests/helpers/GamePage.java @src/test/java/com/roderunner/tests/BasePlaywrightTest.java Generate a Java test method for AgentGeneratedTests that verifies the coin display shows the emoji prefix during gameplay. Return only the method body with @Test and @DisplayName annotations." >> src/test/java/com/roderunner/tests/AgentGeneratedTests.java
cat src/test/java/com/roderunner/tests/AgentGeneratedTests.java
```

Then manually paste the generated code into `AgentGeneratedTests.java`.

---

## Step 04-D — Add Tests Using a Text Editor or VS Code

Open `AgentGeneratedTests.java` in your preferred editor:

```bash
# Using VS Code from the terminal
code src/test/java/com/roderunner/tests/AgentGeneratedTests.java

# Or nano
nano src/test/java/com/roderunner/tests/AgentGeneratedTests.java
```

Paste the generated test methods inside the class body, before the closing `}`.

---

## Step 04-E — Compile and Verify

```bash
mvn test-compile
```

If there are compilation errors, diagnose with CLI:

```bash
mvn test-compile 2>&1 | copilot -sp "Fix this Java compilation error. Show only the corrected lines:"
```

---

## Step 04-F — Run Only the New Tests

```bash
mvn test -Dtest=AgentGeneratedTests
```

If a test fails:

```bash
cat target/surefire-reports/com.roderunner.tests.AgentGeneratedTests.txt | \
  copilot -sp "This Playwright Java test failed. Explain the error and suggest a fix:"
```

---

## Step 04-G — Run All Tests to Check for Regressions

```bash
mvn test
```

Summarize the results:

```bash
cat target/surefire-reports/*.txt | \
  copilot -sp "Summarize these Maven Surefire test results. List passed, failed, and skipped counts per class."
```

---

## Step 04-H — Generate Tests for a Specific Scenario Non-Interactively

Use the `-p` flag for rapid iteration:

```bash
# Generate a test for the best-score scenario
copilot -p "Write a Java JUnit 5 test method for Playwright that verifies the best score never decreases after a replay. Use the GamePage class. The game runs at http://localhost:8080. Return only the method, no class wrapper."
```

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `mvn test-compile` completes without errors
- [ ] `AgentGeneratedTests.java` has at least 5 new test methods
- [ ] `mvn test -Dtest=AgentGeneratedTests` passes all new tests
- [ ] `mvn test` (full suite) passes with 0 failures
- [ ] You used both interactive and non-interactive Copilot CLI modes

---

**Next:** [05 — Run and Report (CLI)](./05-run-and-report.md)
