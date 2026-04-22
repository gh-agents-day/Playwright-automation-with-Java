# Module 03 — Generate Test Scenarios (VS Code Track)

> **Goal:** Use a custom Copilot agent to analyse the game source code and your discovery table, then produce a structured **test scenario document** covering positive, negative, and edge-case categories. No test code is written in this module — only test *designs*.

---

## Why design scenarios before coding?

Jumping straight to code often misses whole categories of risk. Designing scenarios first lets you:
- Reason about coverage deliberately (positive / negative / edge / power-up / performance)
- Spot gaps before implementation
- Get a reviewable artifact that non-engineers can read
- Give the test-generation agent a clear brief in the next module

---

## Step 03-A — Ensure the Server is Still Running

```bash
# In a dedicated terminal
mvn spring-boot:run
```

---

## Step 03-B — Use the Scenario Design Agent

The `.github/agents/test-scenario-agent.agent.md` file is already provided.

In Copilot Chat (Agent mode) choose the `Rode Runner Scenario Design Agent` from the dropdown and give it the following prompt:

```
Analyse the Rode Runner game at http://localhost:8080. 
Use the game source in src/main/resources/static/game.js and produce a full 
test scenario document covering positive, negative, edge-case, power-up, 
and visual categories.
```

---

## Step 03-C — Review and Expand the Scenarios

The agent will produce a table like:

| ID | Category | Title | Preconditions | Steps | Expected Result |
|----|----------|-------|---------------|-------|-----------------|
| POS-01 | Positive | Game loads in idle state | None | Navigate to / | Overlay visible, state="idle" |
| NEG-01 | Negative | Space key ignored before start | Game in idle | Press Space | State remains "idle" |
| … | … | … | … | … | … |

**Your task:** Review the table and add at least 3 scenarios that the agent missed. Hint — think about:
- What happens if the player jumps 3 times?
- What does the coin display look like after a coin is collected?
- What is the best score display after a high-score is achieved?

---

## Step 03-D — Ask Copilot to Suggest Additional Scenarios

In Copilot Chat (Ask mode):

```
Looking at src/main/resources/static/game.js, suggest 5 additional test scenarios 
that are not covered by the positive/negative/edge-case categories. 
Focus on power-up interactions and HUD accuracy.
```

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] You have a scenario document with at least 15 scenarios
- [ ] All 5 categories are represented: POS, NEG, EDG, power-up, visual
- [ ] Each scenario has a unique ID (POS-01, NEG-01, etc.)
- [ ] The agent verified at least 3 scenarios live in the browser

---

**Next:** [04 — Generate Test Suites (VS Code)](./04-generate-test-suites.md)
