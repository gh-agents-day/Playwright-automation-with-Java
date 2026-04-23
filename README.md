# Rode Runner — Java Edition 🏃

> **Endless-sprint browser game powered by Spring Boot, tested with Playwright for Java.**
> Workshop for GitHub Copilot AI-assisted test automation — available in two tracks.

---

## Workshop Tracks

This workshop is available in **two tracks**. Choose the one that fits your setup:

| Track | Interface | Best For |
|-------|-----------|---------|
| 🖥️ **VS Code** | GitHub Copilot Chat + Playwright MCP | Visual, agent-driven, live browser exploration |
| 💻 **Copilot CLI** | GitHub Copilot CLI in terminal | Terminal-native, scriptable, CI-friendly |

Both tracks cover the same content and produce the same results. You can do both!

---

## Quick Start

### 1 — Start the Game Server

```bash
mvn spring-boot:run
```

Open `http://localhost:8080` — you should see the **Rode Runner** game.

### 2 — Run the Tests in another terminal

```bash
mvn test
```

### 3 — Choose Your Workshop Track

| Track | Start Here |
|-------|-----------|
| VS Code | [workshops/vscode/00-prerequisites.md](workshops/vscode/00-prerequisites.md) |
| Copilot CLI | [workshops/cli/00-prerequisites.md](workshops/cli/00-prerequisites.md) |

---

## Project Structure

```
rode-runner-java/
├── pom.xml                                        ← Maven build (Spring Boot + Playwright)
├── .github/
│   ├── copilot-instructions.md                    ← Copilot coding guidelines for tests
│   └── agents/
│       ├── explore-agent.agent.md                 ← Exploration agent (VS Code track)
│       ├── test-scenario-agent.agent.md            ← Scenario design agent
│       ├── test-generator-agent.agent.md           ← Test code generation agent
│       └── report-analyzer-agent.agent.md          ← Failure triage agent
├── src/
│   ├── main/
│   │   ├── java/com/roderunner/
│   │   │   └── RodeRunnerApplication.java         ← Spring Boot entry point
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html                     ← Game UI
│   │       │   ├── game.js                        ← Game engine + __gameState API
│   │       │   └── styles.css                     ← Game styles
│   │       └── application.properties             ← Server config (port 8080)
│   └── test/
│       └── java/com/roderunner/tests/
│           ├── BasePlaywrightTest.java             ← Browser lifecycle (JUnit 5 + Playwright)
│           ├── helpers/
│           │   └── GamePage.java                  ← Page-Object helper
│           ├── PositiveTests.java                 ← Happy-path tests (POS-XX)
│           ├── NegativeTests.java                 ← Adverse-condition tests (NEG-XX)
│           ├── EdgeCaseTests.java                 ← Boundary/timing tests (EDG-XX)
│           └── AgentGeneratedTests.java           ← AI-generated tests (AGENT-XX)
└── workshops/
    ├── vscode/                                    ← VS Code track (5 modules)
    │   ├── 00-prerequisites.md
    │   ├── 01-project-setup.md
    │   ├── 02-explore-with-agent.md
    │   ├── 03-generate-scenarios.md
    │   ├── 04-generate-test-suites.md
    │   └── 05-run-and-report.md
    └── cli/                                       ← Copilot CLI track (5 modules)
        ├── 00-prerequisites.md
        ├── 01-project-setup.md
        ├── 02-explore-with-agent.md
        ├── 03-generate-scenarios.md
        ├── 04-generate-test-suites.md
        └── 05-run-and-report.md
```

---

## Technology Stack

| Layer | Technology |
|-------|-----------|
| Web server | Spring Boot 3.2 |
| Language | Java 17 |
| Build | Maven 3.9 |
| Test framework | JUnit 5 |
| Browser automation | Playwright for Java 1.44 |
| AI assistant (VS Code) | GitHub Copilot Chat + Playwright MCP |
| AI assistant (terminal) | GitHub Copilot CLI |

---

## Available npm Scripts (game server alternatives)

The game is served by Spring Boot. Common Maven commands:

| Command | Purpose |
|---------|---------|
| `mvn spring-boot:run` | Start game server on port 8080 |
| `mvn test` | Run all Playwright tests |
| `mvn test -Dtest=PositiveTests` | Run a single test class |
| `mvn test -Dtest="PositiveTests#pos01*"` | Run a single test method |
| `mvn clean package` | Build executable JAR |

---

## The `window.__gameState` Test API

The game exposes a JavaScript API for Playwright to read and control game state:

| Method | Returns | Description |
|--------|---------|-------------|
| `getState()` | `"idle"` \| `"playing"` \| `"dead"` | Current game state |
| `getScore()` | `number` | Current score |
| `getCoins()` | `number` | Coins collected |
| `getLives()` | `0–3` | Remaining lives |
| `isPlaying()` | `boolean` | State === "playing" |
| `isDead()` | `boolean` | State === "dead" |
| `isDucking()` | `boolean` | Player crouching |
| `hasShield()` | `boolean` | Shield power-up active |
| `hasMagnet()` | `boolean` | Magnet power-up active |
| `hasX2()` | `boolean` | ×2 multiplier active |
| `hasSpeedBoost()` | `boolean` | Speed boost active |
| `forceGameOver()` | `void` | End game immediately |
| `setLives(n)` | `void` | Override lives count |
| `triggerStartGame()` | `void` | Start the game |

---

## License

MIT
