
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for User Story 7.
 * Verifies that a player can open a game invitation.
 */
public class UserStoryTest7 {

    private WebDriver driver;
    private UserStory7 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory7(driver);
    }

    @Test
    public void joinGameThroughInvitationTest() {
        String invitationUrl = System.getProperty("invitationUrl");

        assertTrue(
                invitationUrl != null && !invitationUrl.trim().isEmpty(),
                "An invitation URL must be provided."
        );

        page.openInvitationLink(invitationUrl);
        page.waitForGamePage();

        assertTrue(
                page.getCurrentUrl().contains("/r/"),
                "The browser should open the invited game."
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
