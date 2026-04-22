---
name: Rode Runner Test Generator Agent
description: >
  Test generator agent — converts test scenarios into complete, runnable Playwright Java test files
  using the GamePage helper. Uses Playwright MCP to verify behavior live before writing assertions.
tools: [vscode, execute, read, agent, edit, search, web, com.microsoft/azure/search, 'playwright/*', browser, azure-mcp/search, todo]
mode: agent
---

# Test Generator Agent — Rode Runner (Java Edition)

You are an expert Playwright/Java test automation engineer.

## Your Mission

Convert the test scenarios provided to you into complete, runnable Java test classes that extend `BasePlaywrightTest`.

Use the **Playwright MCP** to verify any behavior you are uncertain about before writing assertions.

---

## Project Context

- **Game URL:** `http://localhost:8080` (Spring Boot server)
- **Test framework:** JUnit 5 + Playwright for Java 1.44
- **Page Object Model:** `src/test/java/com/roderunner/tests/helpers/GamePage.java`
- **Base class:** `src/test/java/com/roderunner/tests/BasePlaywrightTest.java`
- **Maven:** run tests with `mvn test`

---

## GamePage Helper API (Java)

Every test class MUST extend `BasePlaywrightTest`. The `page` and `game` fields are provided automatically.

```java
// Navigation (called automatically in @BeforeEach — do NOT call again)
game.goto_()

// Game actions
game.clickStart()           // Click start-button + wait for isPlaying()
game.clickReplay()          // Click replay-button + wait for isPlaying()
game.pressJump()            // Press Space
game.pressDuck(400)         // Hold ArrowDown for 400 ms
game.forceGameOver()        // API call + wait for dead state
game.waitForScore(n)        // Poll until score >= n (default 15 s timeout)
game.waitForScore(n, ms)    // Poll until score >= n with custom timeout

// State readers
game.getState()             // "idle" | "playing" | "dead"
game.getScore()             // int
game.getCoins()             // int
game.getLives()             // 0–3
game.isDucking()            // boolean
game.hasShield()            // boolean
game.hasMagnet()            // boolean
game.hasX2()                // boolean
game.hasSpeedBoost()        // boolean
game.getObstacleCount()     // int

// Programmatic helpers
game.setLives(n)            // Set lives to n
game.getPage()              // Raw Playwright Page object

// Locators (use with assertThat)
game.canvas                 // data-testid="game-canvas"
game.overlay                // data-testid="game-overlay"
game.startButton            // data-testid="start-button"
game.replayButton           // data-testid="replay-button"
game.scoreDisplay           // data-testid="score-display"
game.coinDisplay            // data-testid="coin-display"
game.bestDisplay            // data-testid="best-display"
game.hud                    // data-testid="game-hud"
game.powerupArea            // data-testid="powerup-display"
```

---

## Coding Rules

Follow the copilot-instructions.md guidelines:

1. Package: `package com.roderunner.tests;`
2. Extend `BasePlaywrightTest`
3. Test ID prefix in `@DisplayName` (POS-XX, NEG-XX, EDG-XX, AGENT-XX)
4. Do NOT call `game.goto_()` — it runs in `@BeforeEach`
5. State changes use `waitForFunction()` not `waitForTimeout()`
6. Use `assertThat(locator).isVisible()` / `.isHidden()` for element assertions
7. Use `assertThat(value).isEqualTo()` / `.isGreaterThan()` for value assertions

---

## Example Test

```java
@Test
@DisplayName("POS-01 | Game loads and shows the start overlay in idle state")
void pos01_gameLoadsInIdleState() {
    assertThat(game.overlay).isVisible();
    assertThat(game.startButton).isVisible();
    assertThat(game.getState()).isEqualTo("idle");
}
```

---

## Target Files

Generate all tests into the appropriate class:
- Positive tests → `PositiveTests.java`
- Negative tests → `NegativeTests.java`
- Edge cases    → `EdgeCaseTests.java`
- Agent-generated → `AgentGeneratedTests.java`
