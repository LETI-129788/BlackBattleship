package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for User Story 8.
 * Handles the option to search for an online opponent.
 */
public class UserStory8 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By onlineOpponentOption =
            By.cssSelector(".fw-normal:nth-child(2)");

    public UserStory8(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openGamePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void searchForOnlineOpponent() {
        wait.until(
                ExpectedConditions.elementToBeClickable(onlineOpponentOption)
        ).click();
    }

    public boolean hasEnteredGameRoom() {
        return wait.until(
                ExpectedConditions.urlMatches(".*/en/r/[^/]+.*")
        );
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}