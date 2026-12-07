package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class UserStory6SelenidePage {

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

    public static UserStory6SelenidePage openPage() {
        SelenideHelper.configureBrowser();
        open(GAME_URL);
        getWebDriver().manage().window().maximize();
        sleep(1500);
        SelenideHelper.dismissCookies();
        return page(UserStory6SelenidePage.class);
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

    public void verifyInvitationLinkIsVisible() {
        invitationLink.shouldBe(visible, TIMEOUT);
    }

    public String getInvitationLinkText() {
        return invitationLink.shouldBe(visible, TIMEOUT).getText();
    }
}