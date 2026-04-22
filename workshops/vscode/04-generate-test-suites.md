# Module 04 — Generate Test Suites (VS Code Track)

> **Goal:** Use a custom Copilot agent to convert your scenario document into runnable Playwright/Java test classes, then verify they compile and pass.

---

## Step 04-A — Understand the Target File Layout

By the end of this module, your `src/test/` folder will look like:

```
src/test/java/com/roderunner/tests/
├── BasePlaywrightTest.java          ← Shared browser lifecycle (already exists)
├── helpers/
│   └── GamePage.java                ← Page-Object helper (already exists)
├── PositiveTests.java               ← Happy-path tests (extend as needed)
├── NegativeTests.java               ← Adverse-condition tests
├── EdgeCaseTests.java               ← Boundary / timing tests
└── AgentGeneratedTests.java         ← AI-generated mixed tests ← fill this in
```

Each test class follows the same pattern:

```java
package com.roderunner.tests;

import org.junit.jupiter.api.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("POS — Positive Tests")
class PositiveTests extends BasePlaywrightTest {

    @Test
    @DisplayName("POS-01 | Game loads and shows the start overlay")
    void pos01_gameLoadsInIdleState() {
        assertThat(game.overlay).isVisible();
        assertThat(game.getState()).isEqualTo("idle");
    }
}
```

---

## Step 04-B — Use the Test Generator Agent

The `.github/agents/test-generator-agent.agent.md` file is already provided.

Open Copilot Chat in **Agent mode** and choose the `Rode Runner Test Generator Agent` from the dropdown. Then give it the following prompt:

```
Convert the following scenarios into Java test methods 
for AgentGeneratedTests.java. Use the GamePage helper. 
Verify each behavior live at http://localhost:8080 before writing assertions.

[paste your scenario table from Module 03 here]
```

The agent will:
1. Verify each behavior using the Playwright MCP
2. Generate complete Java test methods
3. Return code ready to paste into `AgentGeneratedTests.java`

---

## Step 04-C — Add the Generated Tests

1. Open `src/test/java/com/roderunner/tests/AgentGeneratedTests.java`.
2. Paste the agent-generated test methods inside the class body.
3. Make sure each method has:
   - A unique `@DisplayName` with an AGENT-XX prefix
   - `@Test` annotation
   - No call to `game.goto_()` (it runs automatically)

---

## Step 04-D — Compile and Run the New Tests

```bash
mvn test
```

If compilation fails, ask Copilot Chat to fix it:

```
Fix the compilation error in AgentGeneratedTests.java:
[paste the error message]
```

If a test fails, ask:

```
This test failed with the following error. Suggest a fix:
@DisplayName("AGENT-XX | ...")
[paste error output]
```

---

## Step 04-E — Run a Single Test Class

To run only the agent-generated tests:

```bash
mvn test -Dtest=AgentGeneratedTests
```

---Rode Runner Report Analyzer Agent
## Checkpoint ✅

Before moving on, confirm:

- [ ] `mvn test` compiles without errors
- [ ] All pre-existing tests still pass
- [ ] `AgentGeneratedTests.java` has at least 4 new agent-generated tests
- [ ] All new tests pass
---

**Next:** [05 — Run and Report (VS Code)](./05-run-and-report.md)
