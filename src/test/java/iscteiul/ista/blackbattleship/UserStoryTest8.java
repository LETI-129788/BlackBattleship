package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for User Story 8.
 * Verifies that a player can start searching for a random opponent.
 */
public class UserStoryTest8 {

    private WebDriver driver;
    private UserStory8 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory8(driver);
    }

    @Test
    public void searchForOnlineOpponentTest() {
        page.openGamePage();
        page.searchForOnlineOpponent();

        assertTrue(
                page.hasEnteredGameRoom(),
                "The player should be redirected to a game room after selecting a random opponent."
        );

        assertTrue(
                page.getCurrentUrl().contains("/en/r/"),
                "The URL should identify a game room."
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}