# Rode Runner Java — Copilot Instructions

**Project:** AI-assisted test automation workshop for an endless-sprint browser game using Playwright/Java + Spring Boot.

---

## Build, Test & Run

### Maven Commands

| Command | Purpose |
|---------|---------|
| `mvn spring-boot:run` | Start game server on `http://localhost:8080` |
| `mvn test` | Run all Playwright tests |
| `mvn test -Dtest=PositiveTests` | Run a single test class |
| `mvn test -Dtest=PositiveTests#pos01*` | Run specific test methods matching pattern |
| `mvn clean package` | Build executable JAR |

### Quick Development Loop

1. Start the server (in one terminal):
   ```bash
   mvn spring-boot:run
   ```

2. Run tests (in another terminal):
   ```bash
   mvn test
   ```

---

## High-Level Architecture

### Three Layers

1. **Game Server** (`src/main/java/com/roderunner/RodeRunnerApplication.java`)
   - Spring Boot 3.2 serves static game files and exposes a test API via `window.__gameState`
   - Runs on port 8080

2. **Game UI** (`src/main/resources/static/`)
   - `index.html` — markup with stable `data-testid` attributes
   - `game.js` — game engine, physics, and the `window.__gameState` JavaScript API
   - `styles.css` — visual styling

3. **Test Suite** (`src/test/java/com/roderunner/tests/`)
   - `BasePlaywrightTest.java` — browser lifecycle management (JUnit 5 + Playwright)
   - `GamePage.java` — Page-Object helper wrapping the `window.__gameState` API and Locators
   - Four test classes: `PositiveTests`, `NegativeTests`, `EdgeCaseTests`, `AgentGeneratedTests`

### Test Class Organization

Each test class targets a different test category and uses a unique ID prefix in `@DisplayName`:

- **PositiveTests** — happy-path scenarios (POS-01, POS-02, …)
- **NegativeTests** — adverse conditions (NEG-01, NEG-02, …)
- **EdgeCaseTests** — boundary/timing scenarios (EDG-01, EDG-02, …)
- **AgentGeneratedTests** — AI-generated test cases (AGENT-01, AGENT-02, …)

### Browser Lifecycle

Managed by `BasePlaywrightTest`:
- `@BeforeAll` launches Chromium (headless)
- `@BeforeEach` creates a new page and navigates to `http://localhost:8080`
- `@AfterEach` closes the page
- `@AfterAll` closes the browser

All test classes **inherit `page` and `game` fields** — never create your own browser instances.

---

## Key Conventions

### Test Code Structure

Every test class must:

```java
package com.roderunner.tests;

import org.junit.jupiter.api.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("POS — Positive Tests")
class PositiveTests extends BasePlaywrightTest {
    
    @Test
    @DisplayName("POS-01 | Clear, descriptive test name")
    void pos01_descriptiveMethodName() {
        // test body
    }
}
```

### GamePage Helper API

Do **NOT** import Playwright locators or Page directly in tests. Use the `GamePage` helper:

#### Navigation (called automatically in `@BeforeEach`, do NOT call again):
- `game.goto_()` — navigate to game and wait for test API ready

#### Game Actions:
- `game.clickStart()` — click start button + wait for "playing" state
- `game.clickReplay()` — click replay button + wait for "playing" state
- `game.pressJump()` — press Space
- `game.pressDuck(int millis)` — hold ArrowDown for N milliseconds (default 400)
- `game.forceGameOver()` — end game immediately and wait for "dead" state
- `game.waitForScore(int minScore)` — poll until score >= minScore (default 15s timeout)
- `game.waitForScore(int minScore, int timeoutMs)` — poll with custom timeout

#### State Readers (return game state values):
- `game.getState()` — returns `"idle"` | `"playing"` | `"dead"`
- `game.getScore()` — returns current score (int)
- `game.getCoins()` — returns coin count (int)
- `game.getLives()` — returns lives remaining (0–3)
- `game.isDucking()` — returns whether player is crouching
- `game.hasShield()` — returns whether shield power-up is active
- `game.hasMagnet()` — returns whether magnet power-up is active
- `game.hasX2()` — returns whether ×2 score multiplier is active
- `game.hasSpeedBoost()` — returns whether speed boost is active
- `game.getObstacleCount()` — returns number of obstacles on screen

#### Programmatic Helpers:
- `game.setLives(int n)` — override lives count (0–3)
- `game.getPage()` — get raw Playwright `Page` for custom assertions

#### Locators (use with `assertThat()` for visibility):
- `game.canvas` — game render area
- `game.overlay` — start/game-over overlay
- `game.startButton` / `game.replayButton` — UI buttons
- `game.scoreDisplay` / `game.coinDisplay` / `game.bestDisplay` — HUD stats
- `game.hud` / `game.powerupArea` — HUD containers

### Assertion Patterns

**Element visibility:**
```java
assertThat(game.startButton).isVisible();
assertThat(game.overlay).isHidden();
```

**State values:**
```java
assertThat(game.getState()).isEqualTo("playing");
assertThat(game.getScore()).isGreaterThanOrEqualTo(5);
assertThat(game.getLives()).isEqualTo(3);
```

**Custom state polling (for unpredictable timing):**
```java
game.getPage().waitForFunction(
    "(min) => window.__gameState.getScore() >= min",
    minScore,
    new Page.WaitForFunctionOptions().setTimeout(timeoutMs)
);
```

### What NOT to Do

- ❌ Create new `Page` or `Playwright` instances — inherit them from `BasePlaywrightTest`
- ❌ Use CSS class selectors — rely on `data-testid` attributes via `GamePage` locators
- ❌ Use `waitForTimeout()` for assertions — use `waitForFunction()` to poll state
- ❌ Call `game.goto_()` inside tests — it runs in `@BeforeEach`
- ❌ Import Playwright classes into test methods — route through `GamePage`

---

## MCP Server Configuration

### Playwright MCP

This project benefits from **Playwright MCP** for live browser automation during test development and exploration.

**VS Code Setup (GitHub Copilot Chat + Playwright MCP):**

1. Open `.vscode/settings.json` (or create it)
2. Add:
   ```json
   {
     "mcpServers": {
       "playwright": {
         "command": "npx",
         "args": ["@mcp/playwright-server"]
       }
     }
   }
   ```

3. Ensure the game server is running:
   ```bash
   mvn spring-boot:run
   ```

4. Start browsing via Copilot Chat to verify:
   - Navigate to `http://localhost:8080`
   - Interact with the game in real-time
   - Verify behavior before writing assertions

**CLI Setup (GitHub Copilot CLI):**

The Copilot CLI has built-in Playwright support. Agents can use Playwright MCP tools directly to:
- Explore game UI and test API
- Screenshot current state
- Verify assertions live before generating test code
