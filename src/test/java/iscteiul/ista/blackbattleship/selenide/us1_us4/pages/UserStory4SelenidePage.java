package iscteiul.ista.blackbattleship.selenide.us1_us4.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.BattleshipPage;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Page Object com Selenide e Page Factory para a US4 — Consultar a classificação.
 */
public class UserStory4SelenidePage {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    @FindBy(css = "app-game-landing .area-buttons .leaderboard-container app-tournament-leaderboard")
    private SelenideElement embeddedLeaderboard;

    @FindBy(css = "app-game-landing .area-ranka app-ranka-leaderboard table tr.item")
    private ElementsCollection rankaRows;

    @FindBy(xpath = "//app-game-landing//div[contains(@class,'area-buttons')]//a[contains(@class,'btn-link') and normalize-space()='See all']")
    private SelenideElement seeAllLink;

    @FindBy(css = "app-tournament-leaderboard table tr[app-tournament-leaderboard-player].item")
    private ElementsCollection fullLeaderboardRows;

    /**
     * Abre a página inicial da batalha naval e inicializa o Page Object via Page Factory.
     *
     * @return instância inicializada de UserStory4SelenidePage
     */
    public static UserStory4SelenidePage openPage() {
        open(URL);
        getWebDriver().manage().window().maximize();
        sleep(2000);
        executeJavaScript(BattleshipPage.COOKIES);
        return page(UserStory4SelenidePage.class);
    }

    /**
     * Verifica se a classificação incorporada e a lista RANKA são apresentadas na página inicial.
     *
     * @return true se a classificação inicial estiver visível e contiver dados
     */
    public boolean isHomeLeaderboardVisible() {
        embeddedLeaderboard.shouldBe(visible, TIMEOUT);
        rankaRows.shouldHave(sizeGreaterThan(0), TIMEOUT);
        return true;
    }

    /**
     * Navega para a página completa da classificação através da ligação "See all".
     */
    public void openFullLeaderboard() {
        seeAllLink.shouldBe(visible, TIMEOUT).scrollIntoView("{block:'center'}");
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                seeAllLink.click();
                return true;
            } catch (com.codeborne.selenide.ex.UIAssertionError | org.openqa.selenium.WebDriverException e) {
                return false;
            }
        });
        sleep(1200);
        executeJavaScript(BattleshipPage.COOKIES);
    }

    /**
     * Verifica se a página completa da classificação foi carregada com registos de jogadores.
     *
     * @return true se o URL corresponder à classificação e houver linhas visíveis
     */
    public boolean hasFullLeaderboardData() {
        Wait().withTimeout(TIMEOUT).until(driver -> url().contains("/en/t/"));
        fullLeaderboardRows.shouldHave(sizeGreaterThan(0), TIMEOUT);
        return !fullLeaderboardRows.first().getText().trim().isEmpty();
    }
}
