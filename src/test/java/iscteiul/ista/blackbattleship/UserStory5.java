
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class for User Story 5.
 * Contains the locators and operations needed to create
 * a private Battleship game on the PaperGames website.
 */
public class UserStory5 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Locator for the "Play with a friend" button.
     */
    private final By playWithFriendButton =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");

    /**
     * Locator for the invitation link.
     */
    private final By invitationLink =
            By.cssSelector(".copy-text > span");

    /**
     * Initializes the Page Object.
     *
     * @param driver browser WebDriver instance
     */
    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Opens the Battleship website.
     */
    public void openGamePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Clicks the button to create a private game.
     */
    public void createPrivateGame() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(playWithFriendButton)
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", button);

        button.click();
    }

    /**
     * Waits for the invitation link to become visible.
     *
     * @return the invitation link element
     */
    public WebElement getInvitationLink() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(invitationLink)
        );
    }

    /**
     * Checks whether the invitation link is displayed.
     *
     * @return true if the invitation link is visible
     */
    public boolean isInvitationLinkDisplayed() {
        return getInvitationLink().isDisplayed();
    }
}
