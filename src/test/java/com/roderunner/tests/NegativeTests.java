package com.roderunner.tests;

import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * NEG — Negative tests for the Rode Runner game.
 * These tests verify that the game behaves correctly under adverse conditions.
 */
@DisplayName("NEG — Negative Tests")
class NegativeTests extends BasePlaywrightTest {

    @Test
    @DisplayName("NEG-01 | Pressing Space before starting does not change game state")
    void neg01_spaceKeyIgnoredInIdleState() {
        game.pressJump();
        assertThat(game.getState()).isEqualTo("idle");
        assertThat(game.overlay).isVisible();
    }

    @Test
    @DisplayName("NEG-02 | Pressing ArrowDown before starting does not duck the player")
    void neg02_duckIgnoredInIdleState() {
        game.getPage().keyboard().down("ArrowDown");
        game.getPage().waitForTimeout(200);
        game.getPage().keyboard().up("ArrowDown");

        assertThat(game.isDucking()).isFalse();
        assertThat(game.getState()).isEqualTo("idle");
    }

    @Test
    @DisplayName("NEG-03 | Lives decrease to 0 and game transitions to dead state")
    void neg03_livesDepletionEndsGame() {
        game.clickStart();
        game.forceGameOver();

        assertThat(game.getLives()).isEqualTo(0);
        assertThat(game.getState()).isEqualTo("dead");
    }

    @Test
    @DisplayName("NEG-04 | Score is shown in the Game Over overlay")
    void neg04_scoreShownOnGameOver() {
        game.clickStart();
        game.waitForScore(5);
        game.forceGameOver();

        assertThat(game.overlay).isVisible();
        assertThat(game.getPage().getByTestId("final-score")).isVisible();
    }

    @Test
    @DisplayName("NEG-05 | Best score never decreases after replay")
    void neg05_bestScoreNeverDecreases() {
        game.clickStart();
        game.waitForScore(10);
        int firstScore = game.getScore();
        game.forceGameOver();

        // Replay immediately (very low score)
        game.clickReplay();
        game.forceGameOver();

        int displayedBest = Integer.parseInt(
            game.bestDisplay.innerText().trim()
        );
        assertThat(displayedBest).isGreaterThanOrEqualTo(firstScore);
    }

    @Test
    @DisplayName("NEG-06 | Replay button is absent during idle state")
    void neg06_replayButtonAbsentInIdleState() {
        // The replay button is injected into the DOM only on game-over
        assertThat(game.replayButton).isHidden();
    }

    @Test
    @DisplayName("NEG-07 | Start button is absent during active gameplay")
    void neg07_startButtonAbsentDuringPlay() {
        game.clickStart();
        assertThat(game.startButton).isHidden();
    }
}
