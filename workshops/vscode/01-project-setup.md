# Module 01 — Project Setup (VS Code Track)

> **Goal:** Build the project, start the Spring Boot game server, and confirm Playwright can discover and run the existing tests.
> You should be in the **project root** (`rode-runner-java/`) for every command in this module.

---

## Step 01-A — Build the Project

```bash
mvn clean compile
```

Expected: `BUILD SUCCESS`. Maven downloads dependencies (~50 MB first time, including Playwright for Java).

---

## Step 01-B — Start the Spring Boot Game Server

Open a **dedicated terminal** (keep it running throughout the workshop):

```bash
mvn spring-boot:run
```

Expected output includes:
```
Tomcat started on port 8080
Started RodeRunnerApplication in X.XXX seconds
```

Open your browser at `http://localhost:8080`. You should see the **Rode Runner** game with a canvas and a **START GAME** button.

---

## Step 01-C — Explore the Project Structure in VS Code

Open the Explorer panel (`Ctrl+Shift+E`). The key files are:

```
rode-runner-java/
├── pom.xml                                        ← Maven build file
├── src/main/java/com/roderunner/
│   └── RodeRunnerApplication.java                 ← Spring Boot entry point
├── src/main/resources/static/
│   ├── index.html                                 ← Game UI (served at /)
│   ├── game.js                                    ← Game engine + window.__gameState API
│   └── styles.css                                 ← Game styles
└── src/test/java/com/roderunner/tests/
    ├── BasePlaywrightTest.java                    ← Browser lifecycle (shared)
    ├── helpers/GamePage.java                      ← Page-Object helper
    ├── PositiveTests.java                         ← Happy-path tests
    ├── NegativeTests.java                         ← Adverse-condition tests
    ├── EdgeCaseTests.java                         ← Boundary/timing tests
    └── AgentGeneratedTests.java                   ← Tests you write with Copilot
```

---

## Step 01-D — Run the Existing Tests

Open a **second terminal** (leave the server running in the first):

```bash
mvn test
```

Maven compiles and runs all `*Tests.java` classes via JUnit 5 + Playwright.

> **Note:** The first run may take longer as Playwright downloads browser binaries.

Expected output:
```
[INFO] Tests run: N, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

---

## Step 01-E — View Test Results in VS Code

1. Open the **Test Explorer** panel (`Ctrl+Shift+P` → "Testing: Focus on Test Explorer View").
2. You should see the test tree with `PositiveTests`, `NegativeTests`, `EdgeCaseTests`, and `AgentGeneratedTests`.
3. Click ▶ on any test to run it individually.
4. Click the ✓ or ✗ icon next to a test to see its output.

---

## Step 01-F — Open the Integrated Browser

1. Press `Ctrl+Shift+P`, type **"Simple Browser: Show"**, and press Enter.
2. Navigate to `http://localhost:8080`.
3. Verify the game loads with a canvas and a **START GAME** button.
4. Open DevTools in VS Code's integrated browser and run in the console:
   ```javascript
   window.__gameState.getState()
   ```
   Expected: `"idle"`

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `mvn clean compile` completes with `BUILD SUCCESS`
- [ ] `mvn spring-boot:run` starts the server on port 8080
- [ ] `http://localhost:8080` shows the Rode Runner game
- [ ] `mvn test` runs all tests with 0 failures
- [ ] VS Code Test Explorer shows the test tree
- [ ] `window.__gameState.getState()` returns `"idle"` in the browser console

---

**Next:** [02 — Explore the App with a Copilot Agent (VS Code)](./02-explore-with-agent.md)
