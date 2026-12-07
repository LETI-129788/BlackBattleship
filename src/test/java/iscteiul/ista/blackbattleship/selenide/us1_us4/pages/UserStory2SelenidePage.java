package iscteiul.ista.blackbattleship.selenide.us1_us4.pages;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.selenide.SelenideHelper;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

/**
 * Page Object com Selenide e Page Factory para a US2 — Consultar as regras.
 */
public class UserStory2SelenidePage {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    @FindBy(xpath = "//div[contains(@class,'cms-content')]//h2[normalize-space()='Rules of Battleship game online']")
    private SelenideElement rulesHeading;

    @FindBy(css = "app-game-landing div.cms-content")
    private SelenideElement rulesContainer;

    /**
     * Abre a página inicial da batalha naval e inicializa o Page Object via Page Factory.
     *
     * @return instância inicializada de UserStory2SelenidePage
     */
    public static UserStory2SelenidePage openPage() {
        SelenideHelper.configureBrowser();
        open(URL);
        getWebDriver().manage().window().maximize();
        sleep(1500);
        SelenideHelper.dismissCookies();
        return page(UserStory2SelenidePage.class);
    }

    /**
     * Desloca a vista até à secção das regras do jogo.
     */
    public void scrollToRules() {
        rulesHeading.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        sleep(800);
    }

    /**
     * Verifica se o cabeçalho das regras está visível.
     *
     * @return true se o cabeçalho das regras estiver visível
     */
    public boolean isRulesHeadingVisible() {
        return rulesHeading.shouldBe(visible, TIMEOUT).isDisplayed();
    }

    /**
     * Valida que o conteúdo das regras aborda tabuleiros, navios e ataques.
     *
     * @return true se os três conceitos estiverem presentes no texto das regras
     */
    public boolean rulesCoverBoardsShipsAndAttacks() {
        String text = rulesContainer.shouldBe(visible, TIMEOUT).getText().toLowerCase();
        boolean hasBoards = text.contains("10x10") || text.contains("grid");
        boolean hasShips = text.contains("ship") || text.contains("fleet");
        boolean hasAttacks = text.contains("shot") || text.contains("hit") || text.contains("miss");
        return hasBoards && hasShips && hasAttacks;
    }
}
