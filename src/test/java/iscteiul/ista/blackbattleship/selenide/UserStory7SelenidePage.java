package iscteiul.ista.blackbattleship.selenide;
import java.time.Duration;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.BattleshipPage;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class UserStory7SelenidePage {

    private static final String GAME_URL =
            "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    @FindBy(css = "button.btn.btn-lg.btn-light")
    private SelenideElement playWithFriendButton;

    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(css = "button[type='submit']")
    private SelenideElement continueButton;

    @FindBy(css = ".copy-text > span")
    private SelenideElement invitationLink;

    @FindBy(xpath = "//button[contains(@class,'btn-secondary') and normalize-space()='Play']")
    private SelenideElement joinPlayButton;

    public static UserStory7SelenidePage openGamePage() {
        open(GAME_URL);
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        return page(UserStory7SelenidePage.class);
    }

    public void createPrivateGame() {
        playWithFriendButton.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                playWithFriendButton.click();
                return true;
            } catch (com.codeborne.selenide.ex.UIAssertionError | org.openqa.selenium.WebDriverException e) {
                return false;
            }
        });
        sleep(1000);
        executeJavaScript(BattleshipPage.COOKIES);
    }

    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible, TIMEOUT).setValue(nickname);
        continueButton.shouldBe(enabled, TIMEOUT).click();
    }

    public String getInvitationLink() {
        return invitationLink
                .shouldBe(visible, TIMEOUT)
                .getText()
                .trim();
    }

    public void openInvitation(String invitationUrl) {
        open(invitationUrl);
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        joinPlayButton.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                joinPlayButton.click();
                return true;
            } catch (com.codeborne.selenide.ex.UIAssertionError | org.openqa.selenium.WebDriverException e) {
                return false;
            }
        });
        sleep(1200);
        executeJavaScript(BattleshipPage.COOKIES);
    }

    public boolean isGamePageOpen() {
        return com.codeborne.selenide.WebDriverRunner.url().contains("/r/");
    }
}