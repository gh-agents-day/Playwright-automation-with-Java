package com.roderunner.tests;

import com.microsoft.playwright.*;
import com.roderunner.tests.helpers.GamePage;
import org.junit.jupiter.api.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Base class — manages one Playwright browser per test class.
 * Sub-classes inherit {@code page} and {@code game} and can override
 * {@link #setupBrowser()} to swap to Firefox or WebKit.
 */
abstract class BasePlaywrightTest {

    protected static Playwright playwright;
    protected static Browser     browser;

    protected Page     page;
    protected GamePage game;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        setupBrowser();
    }

    static void setupBrowser() {
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(true)
        );
    }

    @AfterAll
    static void closeBrowser() {
        if (browser != null)   browser.close();
        if (playwright != null) playwright.close();
    }

    @BeforeEach
    void openPage() {
        page = browser.newPage();
        game = new GamePage(page);
        game.goto_();
    }

    @AfterEach
    void closePage() {
        if (page != null) page.close();
    }
}
