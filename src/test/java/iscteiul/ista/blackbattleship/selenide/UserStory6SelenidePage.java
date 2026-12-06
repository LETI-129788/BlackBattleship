package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

public class UserStory6SelenidePage {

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

    public static UserStory6SelenidePage openPage() {
        open(GAME_URL);
        return page(UserStory6SelenidePage.class);
    }

    public void createPrivateGame() {
        playWithFriendButton.shouldBe(visible).click();
    }

    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.click();
    }

    public void verifyInvitationLinkIsVisible() {
        invitationLink.shouldBe(visible);
    }

    public String getInvitationLinkText() {
        return invitationLink.shouldBe(visible).getText();
    }
}