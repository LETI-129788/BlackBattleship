
package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.BattleshipPage;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

/**
 * Page Object for User Story 5 using Selenide.
 * Handles the creation of a private Battleship game.
 */
public class UserStory5SelenidePage {

    private static final String GAME_URL =
            "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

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
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        return page(UserStory5SelenidePage.class);
    }

    /**
     * Starts a private game.
     */
    public void startPrivateGame() {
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
    /**
     * Checks that the invitation link is visible.
     */
    public void verifyInvitationLinkIsVisible() {
        invitationLink.shouldBe(visible, TIMEOUT);
    }
}
