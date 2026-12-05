package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.clickable;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory8SelenidePage {

    private static final String GAME_URL =
            "https://papergames.io/en/battleship";

    @FindBy(css = ".fw-normal:nth-child(2)")
    private SelenideElement onlineOpponentOption;

    public static UserStory8SelenidePage openPage() {
        open(GAME_URL);
        return page(UserStory8SelenidePage.class);
    }

    public void searchForOnlineOpponent() {
        onlineOpponentOption.shouldBe(clickable).click();
    }

    public boolean hasEnteredGameRoom() {
        return com.codeborne.selenide.Selenide.Wait()
                .withTimeout(java.time.Duration.ofSeconds(30))
                .until(driver ->
                        driver.getCurrentUrl().matches(".*/en/r/[^/]+.*")
                );
    }

    public String getCurrentUrl() {
        return url();
    }
}