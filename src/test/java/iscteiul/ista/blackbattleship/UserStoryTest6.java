
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for User Story 6.
 * Checks whether the invitation link is made available.
 */
public class UserStoryTest6 {

    private WebDriver driver;
    private UserStory6 page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory6(driver);
    }

    @Test
    public void invitationLinkIsAvailableTest() {
        page.openGamePage();
        page.createPrivateGame();

        assertTrue(
                page.isInvitationLinkAvailable(),
                "The invitation link should be available."
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
