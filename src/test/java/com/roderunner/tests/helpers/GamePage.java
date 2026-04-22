package com.roderunner.tests.helpers;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * GamePage — Page-Object helper for the Rode Runner game.
 *
 * Mirrors the JavaScript GamePage.js helper used in the original Node workshop.
 * Every test imports this class and calls {@link #goto()} as its first action.
 *
 * Stable selectors are based on {@code data-testid} attributes in {@code index.html}.
 */
public class GamePage {

    private final Page page;

    // ── Locators ──────────────────────────────────────────────────────────────
    public final Locator canvas;
    public final Locator overlay;
    public final Locator startButton;
    public final Locator replayButton;
    public final Locator scoreDisplay;
    public final Locator coinDisplay;
    public final Locator bestDisplay;
    public final Locator hud;
    public final Locator powerupArea;

    public GamePage(Page page) {
        this.page = page;

        this.canvas       = page.getByTestId("game-canvas");
        this.overlay      = page.getByTestId("game-overlay");
        this.startButton  = page.getByTestId("start-button");
        this.replayButton = page.getByTestId("replay-button");
        this.scoreDisplay = page.getByTestId("score-display");
        this.coinDisplay  = page.getByTestId("coin-display");
        this.bestDisplay  = page.getByTestId("best-display");
        this.hud          = page.getByTestId("game-hud");
        this.powerupArea  = page.getByTestId("powerup-display");
    }

    // ── Navigation ────────────────────────────────────────────────────────────

    /** Navigate to the game root and wait until the test API is ready. */
    public void goto_() {
        page.navigate("http://localhost:8080");
        page.waitForFunction("() => typeof window.__gameState !== 'undefined'");
    }

    // ── Game actions ──────────────────────────────────────────────────────────

    /** Click Start and wait until the game is in "playing" state. */
    public void clickStart() {
        startButton.click();
        page.waitForFunction("() => window.__gameState.isPlaying()");
    }

    /** Click Replay and wait until the game is in "playing" state. */
    public void clickReplay() {
        replayButton.click();
        page.waitForFunction("() => window.__gameState.isPlaying()");
    }

    /** Press the Space key (triggers a jump). */
    public void pressJump() {
        page.keyboard().press("Space");
    }

    /**
     * Hold ArrowDown for {@code millis} milliseconds (triggers duck).
     * @param millis how long to hold the key (default: 400)
     */
    public void pressDuck(int millis) {
        page.keyboard().down("ArrowDown");
        page.waitForTimeout(millis);
        page.keyboard().up("ArrowDown");
    }

    /** Default duck duration of 400 ms. */
    public void pressDuck() {
        pressDuck(400);
    }

    /**
     * Force game over via the test API and wait for the dead state.
     */
    public void forceGameOver() {
        page.evaluate("() => window.__gameState.forceGameOver()");
        page.waitForFunction("() => window.__gameState.isDead()");
    }

    /**
     * Poll until score reaches at least {@code minScore}.
     * @param minScore target score
     * @param timeoutMs maximum wait in milliseconds
     */
    public void waitForScore(int minScore, int timeoutMs) {
        page.waitForFunction(
            "(min) => window.__gameState.getScore() >= min",
            minScore,
            new Page.WaitForFunctionOptions().setTimeout(timeoutMs)
        );
    }

    /** Wait for score with default timeout of 15 seconds. */
    public void waitForScore(int minScore) {
        waitForScore(minScore, 15_000);
    }

    // ── State readers ─────────────────────────────────────────────────────────

    /** @return "idle" | "playing" | "dead" */
    public String getState() {
        return (String) page.evaluate("() => window.__gameState.getState()");
    }

    /** @return current score */
    public int getScore() {
        return ((Number) page.evaluate("() => window.__gameState.getScore()")).intValue();
    }

    /** @return current coin count */
    public int getCoins() {
        return ((Number) page.evaluate("() => window.__gameState.getCoins()")).intValue();
    }

    /** @return current lives remaining (0–3) */
    public int getLives() {
        return ((Number) page.evaluate("() => window.__gameState.getLives()")).intValue();
    }

    /** @return whether the player is currently ducking */
    public boolean isDucking() {
        return (Boolean) page.evaluate("() => window.__gameState.isDucking()");
    }

    /** @return whether the shield power-up is active */
    public boolean hasShield() {
        return (Boolean) page.evaluate("() => window.__gameState.hasShield()");
    }

    /** @return whether the magnet power-up is active */
    public boolean hasMagnet() {
        return (Boolean) page.evaluate("() => window.__gameState.hasMagnet()");
    }

    /** @return whether the ×2 score multiplier is active */
    public boolean hasX2() {
        return (Boolean) page.evaluate("() => window.__gameState.hasX2()");
    }

    /** @return whether the speed boost power-up is active */
    public boolean hasSpeedBoost() {
        return (Boolean) page.evaluate("() => window.__gameState.hasSpeedBoost()");
    }

    /** @return the number of obstacles currently on screen */
    public int getObstacleCount() {
        return ((Number) page.evaluate("() => window.__gameState.getObstacleCount()")).intValue();
    }

    // ── Programmatic test helpers ─────────────────────────────────────────────

    /** Set the player's lives to a specific value (0–3). */
    public void setLives(int lives) {
        page.evaluate("(n) => window.__gameState.setLives(n)", lives);
    }

    /** Exposes the raw Playwright {@link Page} for custom assertions. */
    public Page getPage() {
        return page;
    }
}
