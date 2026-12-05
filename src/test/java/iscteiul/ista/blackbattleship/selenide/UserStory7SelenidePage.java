package iscteiul.ista.blackbattleship.selenide;
import java.time.Duration;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

public class UserStory7SelenidePage {

    private static final String GAME_URL =
            "https://papergames.io/en/battleship";

    @FindBy(css = "button.btn.btn-lg.btn-light")
    private SelenideElement playWithFriendButton;

    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(css = "button[type='submit']")
    private SelenideElement continueButton;

    @FindBy(css = ".copy-text > span")
    private SelenideElement invitationLink;

    public static UserStory7SelenidePage openGamePage() {
        open(GAME_URL);
        return page(UserStory7SelenidePage.class);
    }

    public void createPrivateGame() {
        playWithFriendButton.shouldBe(visible).click();
    }

    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(enabled).click();
    }

    public String getInvitationLink() {
        return invitationLink
                .shouldBe(visible, Duration.ofSeconds(15))
                .getText()
                .trim();
    }

    public void openInvitation(String invitationUrl) {
        open(invitationUrl);
    }

    public boolean isGamePageOpen() {
        return com.codeborne.selenide.WebDriverRunner.url().contains("/r/");
    }
}