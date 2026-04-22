# Module 03 — Generate Test Scenarios (Copilot CLI Track)

> **Goal:** Use **GitHub Copilot CLI** to analyse the game source and discovery summary from Module 02, and produce a structured test scenario document — entirely from the terminal.

---

## Step 03-A — Ensure the Server is Still Running

```bash
mvn spring-boot:run
```

---

## Step 03-B — Generate a Full Scenario Document

Start an interactive Copilot CLI session:

```bash
copilot
```

Paste this prompt (use `@` to include relevant source files):

use `/agent` to choose the `Rode Runner Scenario Design Agent`, then paste:
```
@src/main/resources/static/game.js
@src/main/resources/static/index.html

You are an expert QA analyst. Produce a structured test scenario document 
for the Rode Runner browser game. Include the following categories:

1. Positive scenarios (POS) — happy-path flows that must always work
2. Negative scenarios (NEG) — adverse conditions, invalid inputs
3. Edge-case scenarios (EDG) — boundary conditions and timing
4. Power-up scenarios (PU) — shield, magnet, x2, speed-boost behaviors  
5. Visual/UI scenarios (VIS) — HUD accuracy, overlay content

For each scenario, provide:
ID | Category | Title | Preconditions | Steps | Expected Result

Do NOT write Java code. Scenarios are plain-language test designs.
Produce at least 20 scenarios total in scenarios.md.
```

---

## Step 03-C — Non-Interactive Scenario Generation (optional)

```bash
copilot -p "@src/main/resources/static/game.js @src/main/resources/static/index.html Generate 20+ test scenarios for the Rode Runner game across positive, negative, edge-case, power-up, and visual categories. Format as a Markdown table." > scenarios.md
```

Review `scenarios.md`:

```bash
cat scenarios.md
```

---

## Step 03-D — Identify Coverage Gaps

```bash
copilot
```

```
@scenarios.md
@src/test/java/com/roderunner/tests/PositiveTests.java
@src/test/java/com/roderunner/tests/NegativeTests.java
@src/test/java/com/roderunner/tests/EdgeCaseTests.java

Compare my scenario document with the existing tests. 
Which scenarios are not yet covered by the existing Java tests?
List the gaps as new scenario IDs to add.
```

---

## Step 03-E — Non-Interactive Scenario Generation (optional)

You can also generate scenarios non-interactively:

```bash
copilot -p "Given this game state machine (idle->playing->dead->playing) and these selectors (start-button, replay-button, game-overlay, score-display, coin-display, best-display, final-score), suggest 5 edge-case scenarios for a Playwright test suite. Format as a numbered list."
```

---

## Step 03-F — Validate Scenario Completeness

```bash
copilot
```

```
@scenarios.md
Review my test scenario document. Are there any obvious gaps? 
Check that I have coverage for:
- All 3 game states (idle, playing, dead)
- All 4 power-up types (shield, magnet, x2, speedBoost)
- Jump and duck mechanics
- Score and coin display accuracy
- Best-score persistence
- Replay flow
```

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] `scenarios.md` exists and has at least 20 scenarios
- [ ] All 5 categories are represented
- [ ] Coverage gaps have been identified
- [ ] Each scenario has a unique ID

---

**Next:** [04 — Generate Test Suites (CLI)](./04-generate-test-suites.md)
