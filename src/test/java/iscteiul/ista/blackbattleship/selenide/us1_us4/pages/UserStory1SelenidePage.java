package iscteiul.ista.blackbattleship.selenide.us1_us4.pages;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.BattleshipPage;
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

/**
 * Page Object com Selenide e Page Factory para a US1 — Definir nickname.
 */
public class UserStory1SelenidePage {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(25);

    @FindBy(xpath = "//app-game-landing//button[.//span[normalize-space()='Play vs robot']]")
    private SelenideElement playVsRobotButton;

    @FindBy(css = "app-guest-registration-dialog input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    @FindBy(css = "app-guest-registration-dialog button[type='submit']")
    private SelenideElement continueButton;

    @FindBy(css = "span[appprofileopener].text-truncate")
    private SelenideElement roomProfileNickname;

    @FindBy(css = "app-user-menu .name-credit .text-truncate")
    private SelenideElement sidebarNickname;

    /**
     * Abre a página inicial da batalha naval e inicializa o Page Object via Page Factory.
     *
     * @return instância inicializada de UserStory1SelenidePage
     */
    public static UserStory1SelenidePage openPage() {
        open(URL);
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        return page(UserStory1SelenidePage.class);
    }

    /**
     * Abre o diálogo de registo de convidado e submete o nickname indicado.
     *
     * @param nickname nome de utilizador a definir
     */
    public void defineNickname(String nickname) {
        playVsRobotButton.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                playVsRobotButton.click();
                return true;
            } catch (com.codeborne.selenide.ex.UIAssertionError | org.openqa.selenium.WebDriverException e) {
                return false;
            }
        });
        sleep(1200);
        executeJavaScript(BattleshipPage.COOKIES);

        nicknameInput.shouldBe(visible, TIMEOUT).setValue(nickname);
        continueButton.shouldBe(enabled, TIMEOUT).click();

        sleep(1500);
        executeJavaScript(BattleshipPage.COOKIES);
    }

    /**
     * Verifica e devolve o nickname apresentado na interface após a definição.
     *
     * @return texto do nickname visível na interface
     */
    public String getDisplayedNickname() {
        return Wait().withTimeout(TIMEOUT).until(driver -> {
            if (roomProfileNickname.is(visible)) {
                String text = roomProfileNickname.getText().trim();
                if (!text.isEmpty()) {
                    return text;
                }
            }
            if (sidebarNickname.is(visible)) {
                String text = sidebarNickname.getText().trim();
                if (!text.isEmpty()) {
                    return text;
                }
            }
            return null;
        });
    }
}
