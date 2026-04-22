# Module 02 — Explore the App with Copilot CLI

> **Goal:** Use **GitHub Copilot CLI** to read and analyse the game source code, understand all testable behaviors, and build a discovery map — entirely from the terminal.

> **Note:** Unlike the VS Code track (which uses Playwright MCP to browse live), the CLI track performs static code analysis of the game source, supplemented by live curl/server checks for dynamic verification.

---

## Why explore before writing tests?

- Understand all `data-testid` selectors before coding assertions
- Map every state transition (`idle → playing → dead`) before writing state checks
- Identify the full `window.__gameState` API surface
- Spot risky code paths that need edge-case coverage

---

## Step 02-A — Ensure the Server is Running

```bash
mvn spring-boot:run
```

---

## Step 02-B — Explore the HTML Structure

```bash
copilot
```

```
@src/main/resources/static/index.html
List every element that has a data-testid attribute. 
Format as a table: | Element | data-testid | Initial visibility |
```

Save the output — this is your **selector inventory**.

---

## Step 02-C — Explore the Game State Machine

In the same session:

```
@src/main/resources/static/game.js
Describe the game's state machine. What are the states, what triggers each 
transition, and what changes in the DOM on each transition?
```

Expected output: A description of `idle → playing → dead → playing` flow.

---

## Step 02-D — Map the Full Test API

```
@src/main/resources/static/game.js
The window.__gameState object is defined at the bottom of the file. 
List every method and property it exposes. Include return types and whether 
the method reads state or mutates it.
```

---

## Step 02-E — Identify Risky Behaviors

```
@src/main/resources/static/game.js
As a QA engineer, which parts of this game logic are most likely to have bugs? 
List 5 risky behaviors and explain why they are risky.
```

---

## Step 02-F — Verify Live Behavior with curl

Verify the static files are served correctly:

```bash
# Check the game page loads
curl -s -o /dev/null -w "HTTP %{http_code}\n" http://localhost:8080

# Check game.js is served
curl -s -o /dev/null -w "HTTP %{http_code}\n" http://localhost:8080/game.js

# Check styles.css is served
curl -s -o /dev/null -w "HTTP %{http_code}\n" http://localhost:8080/styles.css
```

All three should return `HTTP 200`.

---

## Step 02-G — Compare with Existing Tests

```
@src/test/java/com/roderunner/tests/PositiveTests.java
@src/test/java/com/roderunner/tests/NegativeTests.java
Looking at these existing tests, what game behaviors are NOT yet covered? 
List gaps as test scenario ideas.
```

---

## Step 02-H — Generate a Discovery Summary

Ask Copilot CLI to create a one-page discovery summary:

use `/agent` to choose the `Rode Runner Exploration Agent`, then paste:

```
@src/main/resources/static/index.html
@src/main/resources/static/game.js
Produce a concise discovery summary for the Rode Runner game. Include:
1. All data-testid selectors
2. All window.__gameState methods  
3. The state machine diagram (text-based)
4. The 5 riskiest behaviors to test
Format as Markdown.
```

Save this output to a file:

```bash
"@src/main/resources/static/index.html @src/main/resources/static/game.js Produce a discovery summary with data-testid selectors, window.__gameState methods, state machine, and top 5 risks." > discovery-summary.md
```

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] You have a list of all `data-testid` selectors
- [ ] You have a description of the `idle → playing → dead` state machine
- [ ] You have a table of all `window.__gameState` methods
- [ ] You have identified at least 5 risky behaviors
- [ ] All static files return HTTP 200

---

**Next:** [03 — Generate Scenarios (CLI)](./03-generate-scenarios.md)
