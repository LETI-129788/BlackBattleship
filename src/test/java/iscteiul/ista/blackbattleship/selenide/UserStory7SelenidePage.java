package iscteiul.ista.blackbattleship.selenide;
import java.time.Duration;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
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
        SelenideHelper.configureBrowser();
        open(GAME_URL);
        getWebDriver().manage().window().maximize();
        sleep(1500);
        SelenideHelper.dismissCookies();
        return page(UserStory7SelenidePage.class);
    }

    public void createPrivateGame() {
        SelenideHelper.safeClick(playWithFriendButton);
        sleep(800);
        SelenideHelper.dismissCookies();
    }

    public void enterNickname(String nickname) {
        SelenideHelper.safeSetValue(nicknameInput, nickname);
        SelenideHelper.safeClick(continueButton);
    }

    public String getInvitationLink() {
        return invitationLink
                .shouldBe(visible, TIMEOUT)
                .getText()
                .trim();
    }

    public void openInvitation(String invitationUrl) {
        SelenideHelper.configureBrowser();
        open(invitationUrl);
        getWebDriver().manage().window().maximize();
        sleep(1500);
        SelenideHelper.dismissCookies();
        SelenideHelper.safeClick(joinPlayButton);
        sleep(800);
        SelenideHelper.dismissCookies();
    }

    public boolean isGamePageOpen() {
        return com.codeborne.selenide.WebDriverRunner.url().contains("/r/");
    }
}