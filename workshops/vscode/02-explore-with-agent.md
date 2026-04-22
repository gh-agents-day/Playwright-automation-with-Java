# Module 02 — Explore the App with a Copilot Agent (VS Code Track)

> **Goal:** Use GitHub Copilot in **Agent mode** with the **Playwright MCP** to autonomously navigate the Rode Runner game in a real browser, discover every interactive element, and map all testable behaviors — without writing a single line of test code yet.

---

## Why "explore first"?

Before writing tests you need to understand:
- What elements exist on the page (selectors, labels, visibility)
- How the game transitions between states (`idle → playing → dead`)
- What `window.__gameState` looks like at each state
- Which behaviors are most risk-prone (fast-path vs edge-path)

The exploration agent does all of this live in a browser and hands you a structured discovery table to refer to in later modules.

---

## Step 02-A — Ensure the Game Server is Running

```bash
# In a dedicated terminal
mvn spring-boot:run
```

Confirm `http://localhost:8080` loads in your browser before continuing.

---

## Step 02-B — Open Copilot Chat in Agent Mode

1. Open Copilot Chat with `Ctrl+Shift+I`.
2. At the bottom of the chat panel, click the **model/mode selector**.
3. Choose **Agent** mode (not "Ask" or "Edit").
4. Verify the 🔧 toolbar button shows **playwright** tools in the list.

---

## Step 02-C — Create and Use the Exploration Agent

The `.github/agents/explore-agent.agent.md` file is already provided.

To invoke it:

1. In Copilot Chat (Agent mode), choose  `Road Runner Exploration Agent` from the dropdown.:
   ```
   Navigate the Rode Runner game at http://localhost:8080, explore it using Playwright tools in vscode integrated browser, and produce a complete discovery table of findings.
   ```
2. Copilot will use the Playwright MCP to open a real browser, navigate the game, and return a structured table.

---

## Step 02-D — Review the Discovery Table

The agent will return a Markdown table similar to:

| # | Element / Behavior | data-testid | States observed | Notes |
|---|-------------------|-------------|-----------------|-------|
| 1 | Start overlay | `game-overlay` | idle | Visible on load |
| 2 | Start button | `start-button` | idle | Triggers game start |
| … | … | … | … | … |

Save this table — you will reference it when designing scenarios in Module 03.

---

## Step 02-E — Interact Manually with the Test API

Open the VS Code Simple Browser (`Ctrl+Shift+P` → "Simple Browser: Show", navigate to `http://localhost:8080`).

Open DevTools (F12) and try these commands in the console:

```javascript
// Idle state inspection
window.__gameState.getState()    // "idle"
window.__gameState.getLives()    // 3
window.__gameState.getScore()    // 0

// Start the game
window.__gameState.triggerStartGame()
window.__gameState.getState()    // "playing"

// Force game over
window.__gameState.forceGameOver()
window.__gameState.getState()    // "dead"
```

---

## Step 02-F — Ask Copilot to Explain the Code

In Copilot Chat (not Agent mode — use Ask mode), paste this prompt:

Reference: `#game.js` is the file that defines the `window.__gameState` API used in the game.

```
Explain the window.__gameState API exposed in #game.js. 
List every method with its return type and purpose. 
Format as a Markdown table.
```

Compare Copilot's output with your manual exploration findings.

---

## Checkpoint ✅

Before moving on, confirm:

- [ ] The exploration agent successfully navigated to `http://localhost:8080`
- [ ] You have a discovery table with all `data-testid` selectors
- [ ] You have observed all three game states: `idle`, `playing`, `dead`
- [ ] You have seen `window.__gameState.getState()` return each state
- [ ] You understand which elements appear/disappear on state transitions

---

**Next:** [03 — Generate Scenarios (VS Code)](./03-generate-scenarios.md)
