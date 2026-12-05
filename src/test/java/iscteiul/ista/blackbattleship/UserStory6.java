
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for User Story 6.
 * Verifies that a private game invitation link is available.
 */
public class UserStory6 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playWithFriendButton =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");

    private final By invitationLink =
            By.cssSelector(".copy-text > span");

    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openGamePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void createPrivateGame() {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(playWithFriendButton)
        );

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});",
                        button
                );

        button.click();
    }

    public String getInvitationLinkText() {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(invitationLink)
        );

        return element.getText();
    }

    public boolean isInvitationLinkAvailable() {
        String link = getInvitationLinkText();
        return link != null && !link.trim().isEmpty();
    }
}
