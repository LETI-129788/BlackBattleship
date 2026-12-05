
package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

/**
 * Page Object for User Story 5 using Selenide.
 * Handles the creation of a private Battleship game.
 */
public class UserStory5SelenidePage {

    private static final String GAME_URL =
            "https://papergames.io/en/battleship";

    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(css = "button[type='submit']")
    private SelenideElement continueButton;

    @FindBy(css = "button.btn.btn-lg.btn-light")
    private SelenideElement playWithFriendButton;

    @FindBy(css = ".copy-text > span")
    private SelenideElement invitationLink;

    /**
     * Opens the Battleship page and initializes this Page Object.
     *
     * @return initialized page object
     */
    public static UserStory5SelenidePage openPage() {
        open(GAME_URL);
        return page(UserStory5SelenidePage.class);
    }

    /**
     * Starts a private game.
     */
    public void startPrivateGame() {
        playWithFriendButton
                .shouldBe(visible)
                .click();
    }

    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(enabled).click();
    }
    /**
     * Checks that the invitation link is visible.
     */
    public void verifyInvitationLinkIsVisible() {
        invitationLink.shouldBe(visible);
    }
}
