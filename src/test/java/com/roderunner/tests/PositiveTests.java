package com.roderunner.tests;

import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * POS — Positive (happy-path) tests for the Rode Runner game.
 */
@DisplayName("POS — Positive Tests")
class PositiveTests extends BasePlaywrightTest {

    @Test
    @DisplayName("POS-01 | Game loads and shows the start overlay in idle state")
    void pos01_gameLoadsInIdleState() {
        assertThat(game.overlay).isVisible();
        assertThat(game.startButton).isVisible();
        assertThat(game.getState()).isEqualTo("idle");
    }

    @Test
    @DisplayName("POS-02 | Clicking Start hides the overlay and enters playing state")
    void pos02_startGameTransition() {
        game.clickStart();

        assertThat(game.overlay).isHidden();
        assertThat(game.getState()).isEqualTo("playing");
    }

    @Test
    @DisplayName("POS-03 | Game starts with 3 lives, score 0, and coins 0")
    void pos03_initialValues() {
        game.clickStart();

        assertThat(game.getLives()).isEqualTo(3);
        assertThat(game.getScore()).isEqualTo(0);
        assertThat(game.getCoins()).isEqualTo(0);
    }

    @Test
    @DisplayName("POS-04 | HUD panels are visible during gameplay")
    void pos04_hudVisible() {
        game.clickStart();

        assertThat(game.hud).isVisible();
        assertThat(game.scoreDisplay).isVisible();
        assertThat(game.coinDisplay).isVisible();
        assertThat(game.bestDisplay).isVisible();
    }

    @Test
    @DisplayName("POS-05 | Score increases while the game is running")
    void pos05_scoreIncreases() {
        game.clickStart();
        game.waitForScore(5);

        assertThat(game.getScore()).isGreaterThanOrEqualTo(5);
    }

    @Test
    @DisplayName("POS-06 | Game over overlay appears after forceGameOver()")
    void pos06_gameOverOverlay() {
        game.clickStart();
        game.forceGameOver();

        assertThat(game.overlay).isVisible();
        assertThat(game.getState()).isEqualTo("dead");
        assertThat(game.replayButton).isVisible();
    }

    @Test
    @DisplayName("POS-07 | Replay button restarts the game in playing state")
    void pos07_replayRestartsGame() {
        game.clickStart();
        game.forceGameOver();
        game.clickReplay();

        assertThat(game.getState()).isEqualTo("playing");
        assertThat(game.getLives()).isEqualTo(3);
        assertThat(game.getScore()).isEqualTo(0);
    }

    @Test
    @DisplayName("POS-08 | Player can jump with Space key")
    void pos08_playerJumps() {
        game.clickStart();
        int groundY = ((Number) game.getPage()
                .evaluate("() => window.__gameState.getPlayerY()")).intValue();

        game.pressJump();
        // Give the physics engine one frame to apply velocity
        game.getPage().waitForFunction(
                "(gY) => window.__gameState.getPlayerY() < gY",
                groundY,
                new com.microsoft.playwright.Page.WaitForFunctionOptions().setTimeout(2000));

        int newY = ((Number) game.getPage()
                .evaluate("() => window.__gameState.getPlayerY()")).intValue();
        assertThat(newY).isLessThan(groundY);
    }

    @Test
    @DisplayName("POS-09 | Game canvas is visible during gameplay")
    void pos09_canvasVisible() {
        game.clickStart();
        assertThat(game.canvas).isVisible();
    }
}
