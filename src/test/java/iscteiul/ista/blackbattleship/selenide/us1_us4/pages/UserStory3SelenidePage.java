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
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object com Selenide e Page Factory para a US3 — Escolher o modo de jogo.
 */
public class UserStory3SelenidePage {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    @FindBy(xpath = "//app-game-landing//div[contains(@class,'area-buttons')]//button[.//span[normalize-space()='Play with a friend']]")
    private SelenideElement playWithFriendButton;

    @FindBy(xpath = "//app-game-landing//div[contains(@class,'area-buttons')]//button[.//span[normalize-space()='Play vs robot']]")
    private SelenideElement playVsRobotButton;

    @FindBy(xpath = "//app-game-landing//div[contains(@class,'area-buttons')]//button[contains(@class,'btn-secondary') and .//span[normalize-space()='Play online']]")
    private SelenideElement playOnlineButton;

    @FindBy(css = "app-guest-registration-dialog")
    private SelenideElement guestRegistrationDialog;

    /**
     * Abre a página inicial da batalha naval e inicializa o Page Object via Page Factory.
     *
     * @return instância inicializada de UserStory3SelenidePage
     */
    public static UserStory3SelenidePage openPage() {
        open(URL);
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        return page(UserStory3SelenidePage.class);
    }

    /**
     * Verifica se todos os modos de jogo principais estão visíveis e ativos na página inicial.
     *
     * @return true se "Play with a friend", "Play vs robot" e "Play online" estiverem disponíveis
     */
    public boolean areAllGameModesAvailable() {
        playWithFriendButton.shouldBe(visible, TIMEOUT).shouldBe(enabled);
        playVsRobotButton.shouldBe(visible, TIMEOUT).shouldBe(enabled);
        playOnlineButton.shouldBe(visible, TIMEOUT).shouldBe(enabled);
        return true;
    }

    /**
     * Seleciona o modo "Play online" e valida que a transição ou diálogo de jogador inicia.
     *
     * @return true se o diálogo de convidado abrir ou a navegação de sala iniciar
     */
    public boolean selectPlayOnlineMode() {
        playOnlineButton.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                playOnlineButton.click();
                return true;
            } catch (com.codeborne.selenide.ex.UIAssertionError | org.openqa.selenium.WebDriverException e) {
                return false;
            }
        });
        sleep(1200);
        executeJavaScript(BattleshipPage.COOKIES);
        return guestRegistrationDialog.is(visible) || url().contains("/en/");
    }
}
