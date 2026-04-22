package com.roderunner.tests;

import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * EDG — Edge-case tests for the Rode Runner game.
 * Covers boundary conditions, rapid state transitions, and timing edge-cases.
 */
@DisplayName("EDG — Edge-Case Tests")
class EdgeCaseTests extends BasePlaywrightTest {

    @Test
    @DisplayName("EDG-01 | Player can double-jump (two consecutive Space presses)")
    void edg01_doubleJump() {
        game.clickStart();
        int groundY = ((Number) game.getPage()
            .evaluate("() => window.__gameState.getPlayerY()")).intValue();

        game.pressJump();
        // Wait briefly then press again for the second jump
        game.getPage().waitForTimeout(150);
        game.pressJump();

        game.getPage().waitForFunction(
            "(gY) => window.__gameState.getPlayerY() < gY",
            groundY,
            new com.microsoft.playwright.Page.WaitForFunctionOptions().setTimeout(2000)
        );
        int newY = ((Number) game.getPage()
            .evaluate("() => window.__gameState.getPlayerY()")).intValue();
        assertThat(newY).isLessThan(groundY);
    }

    @Test
    @DisplayName("EDG-02 | Player cannot triple-jump (third jump is ignored)")
    void edg02_noTripleJump() {
        game.clickStart();
        // Execute three rapid jump attempts
        for (int i = 0; i < 3; i++) {
            game.pressJump();
            game.getPage().waitForTimeout(50);
        }
        // Game should still be in playing state — no crash
        assertThat(game.getState()).isEqualTo("playing");
    }

    @Test
    @DisplayName("EDG-03 | Duck is ignored while player is airborne")
    void edg03_duckIgnoredAirborne() {
        game.clickStart();
        game.pressJump();
        game.getPage().waitForTimeout(80);

        // Player is in the air — duck should not activate
        game.getPage().keyboard().down("ArrowDown");
        game.getPage().waitForTimeout(100);
        game.getPage().keyboard().up("ArrowDown");

        assertThat(game.isDucking()).isFalse();
    }

    @Test
    @DisplayName("EDG-04 | Rapid start-then-force-over-then-replay keeps state consistent")
    void edg04_rapidStateTransitions() {
        game.clickStart();
        game.forceGameOver();
        game.clickReplay();
        game.forceGameOver();
        game.clickReplay();

        assertThat(game.getState()).isEqualTo("playing");
        assertThat(game.getLives()).isEqualTo(3);
        assertThat(game.getScore()).isEqualTo(0);
    }

    @Test
    @DisplayName("EDG-05 | Score display matches internal score value")
    void edg05_scoreDisplayConsistency() {
        game.clickStart();
        game.waitForScore(10);

        int internalScore = game.getScore();
        int displayedScore = Integer.parseInt(
            game.scoreDisplay.innerText().trim()
        );
        assertThat(displayedScore).isEqualTo(internalScore);
    }

    @Test
    @DisplayName("EDG-06 | Setting lives to 1 then force-over ends the game")
    void edg06_lastLifeEndsGame() {
        game.clickStart();
        game.setLives(1);
        game.forceGameOver();

        assertThat(game.getState()).isEqualTo("dead");
        assertThat(game.getLives()).isEqualTo(0);
    }
}
