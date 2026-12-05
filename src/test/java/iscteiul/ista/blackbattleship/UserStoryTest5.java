
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * JUnit test class for User Story 5.
 * Verifies that a user can create a private Battleship game.
 */
public class UserStoryTest5 {

    private WebDriver driver;
    private UserStory5 page;

    /**
     * Opens the browser and initializes the Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory5(driver);
    }

    /**
     * Tests the creation of a private game.
     * Verifies that the invitation link is displayed.
     */
    @Test
    public void createPrivateGameTest() {
        page.openGamePage();
        page.createPrivateGame();

        assertTrue(
                page.isInvitationLinkDisplayed(),
                "The invitation link should be displayed."
        );
    }

    /**
     * Closes the browser after the test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}