package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.BattleshipPage;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory8SelenidePage {

    private static final String GAME_URL =
            "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    @FindBy(xpath = "//app-game-landing//div[contains(@class,'area-buttons')]//button[contains(@class,'btn-secondary') and .//span[normalize-space()='Play online']]")
    private SelenideElement onlineOpponentOption;

    @FindBy(css = "app-guest-registration-dialog input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private SelenideElement continueButton;

    public static UserStory8SelenidePage openPage() {
        open(GAME_URL);
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        return page(UserStory8SelenidePage.class);
    }

    public void searchForOnlineOpponent() {
        onlineOpponentOption.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                onlineOpponentOption.click();
                return true;
            } catch (com.codeborne.selenide.ex.UIAssertionError | org.openqa.selenium.WebDriverException e) {
                return false;
            }
        });
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            return nicknameInput.is(visible) || driver.getCurrentUrl().matches(".*/en/[qr]/[^/]+.*");
        });
        if (nicknameInput.is(visible)) {
            nicknameInput.setValue("Player" + System.currentTimeMillis() % 100000);
            continueButton.shouldBe(enabled, TIMEOUT).click();
        }
    }

    public boolean hasEnteredGameRoom() {
        return com.codeborne.selenide.Selenide.Wait()
                .withTimeout(java.time.Duration.ofSeconds(30))
                .until(driver ->
                        driver.getCurrentUrl().matches(".*/en/[qr]/[^/]+.*")
                );
    }

    public String getCurrentUrl() {
        return url();
    }
}