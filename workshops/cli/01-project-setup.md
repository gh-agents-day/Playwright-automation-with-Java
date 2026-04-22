# Module 01 — Project Setup (Copilot CLI Track)

> **Goal:** Build the project, start the Spring Boot game server, and use Copilot CLI to understand the project structure — all from the terminal.

---

## Step 01-A — Navigate to the Project Root

```bash
cd rode-runner-java
```

---

## Step 01-B — Use Copilot CLI to Understand the Project

Start an interactive session:

```bash
copilot
```

Then ask:

```
Give me an overview of this project. What does the pom.xml do? 
Where is the game code and where are the tests?
```

Copilot CLI reads your project files and provides a contextual explanation.

Exit the session: `Ctrl+C`

---

## Step 01-C — Build the Project

```bash
mvn clean compile
```

Expected: `BUILD SUCCESS`

If there are errors, ask Copilot CLI to diagnose:

```bash
mvn clean compile 2>&1 | copilot -sp "Fix this Maven build error:"
```

---

## Step 01-D — Start the Game Server

Open a **dedicated terminal** and keep it running:

```bash
mvn spring-boot:run
```

Verify the server is up:

```bash
# Non-interactively check the port
copilot -sp "What Maven command checks if port 8080 is in use on this OS?"
```

Or use curl:

```bash
curl -s -o /dev/null -w "%{http_code}" http://localhost:8080
# Expected: 200
```

---

## Step 01-E — Explore the Source with Copilot CLI

In a new terminal (server still running in the other):

```bash
copilot
```

Try these prompts:

```
@src/main/resources/static/game.js 
Explain the window.__gameState API. List every method with its return type.
```

```
@src/test/java/com/roderunner/tests/helpers/GamePage.java
Explain the GamePage class and all its public methods.
```

```
@src/test/java/com/roderunner/tests/BasePlaywrightTest.java
How does BasePlaywrightTest manage the Playwright browser lifecycle?
```

---

## Step 01-F — Run the Existing Tests

In a separate terminal:

```bash
mvn test
```

If tests fail, diagnose with CLI:

```bash
mvn test 2>&1 | tail -50 | copilot -sp "Explain this Maven test failure and suggest a fix:"
```

---

## Step 01-G — Understand the Test Output

Ask Copilot CLI to parse the results:

```bash
cat target/surefire-reports/com.roderunner.tests.PositiveTests.txt | \
  copilot -sp "Summarize these Surefire test results."
```

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `mvn clean compile` completed with `BUILD SUCCESS`
- [ ] `mvn spring-boot:run` started the server on port 8080
- [ ] `curl http://localhost:8080` returns HTTP 200
- [ ] `mvn test` runs all tests with 0 failures
- [ ] Copilot CLI successfully explained `GamePage.java` to you

---

**Next:** [02 — Explore the App with Copilot CLI](./02-explore-with-agent.md)
