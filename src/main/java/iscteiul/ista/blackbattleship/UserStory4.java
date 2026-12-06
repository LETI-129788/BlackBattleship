package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class para a US4 — Consultar a classificação.
 * Encapsula o acesso à tabela de classificação (Daily Leaderboard e RANKA)
 * e a validação dos dados apresentados pela plataforma.
 */
public class UserStory4 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By EMBEDDED_LEADERBOARD = By.cssSelector(
            "app-game-landing .area-buttons .leaderboard-container app-tournament-leaderboard"
    );
    private static final By RANKA_LEADERBOARD = By.cssSelector(
            "app-game-landing .area-ranka app-ranka-leaderboard table tr.item"
    );
    private static final By SEE_ALL_LINK = By.xpath(
            "//app-game-landing//div[contains(@class,'area-buttons')]//a[contains(@class,'btn-link') and normalize-space()='See all']"
    );
    private static final By FULL_LEADERBOARD_ROWS = By.cssSelector(
            "app-tournament-leaderboard table tr[app-tournament-leaderboard-player].item"
    );

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o Page Object para a US4.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /**
     * Abre a página inicial do jogo e fecha o banner de cookies caso apareça.
     */
    public void openPage() {
        driver.get(URL);
        pause(2000);
        dismissCookies();
    }

    /**
     * Verifica se a secção de classificação está visível na página inicial
     * e contém entradas da classificação RANKA.
     *
     * @return true se a classificação inicial estiver visível com dados
     */
    public boolean isHomeLeaderboardVisible() {
        WebElement dailyWidget = wait.until(
                ExpectedConditions.visibilityOfElementLocated(EMBEDDED_LEADERBOARD)
        );
        List<WebElement> rankaRows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(RANKA_LEADERBOARD)
        );
        return dailyWidget.isDisplayed() && !rankaRows.isEmpty();
    }

    /**
     * Acede à página completa da classificação clicando em "See all".
     */
    public void openFullLeaderboard() {
        WebElement seeAll = wait.until(ExpectedConditions.elementToBeClickable(SEE_ALL_LINK));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", seeAll
        );
        wait.until(d -> {
            dismissCookies();
            try {
                seeAll.click();
                return true;
            } catch (ElementClickInterceptedException e) {
                return false;
            }
        });
        pause(1500);
        dismissCookies();
    }

    /**
     * Verifica se a página completa de classificação apresenta URL válida e linhas de jogadores.
     *
     * @return true se a tabela de classificação completa apresentar registos visíveis
     */
    public boolean hasFullLeaderboardData() {
        wait.until(ExpectedConditions.urlContains("/en/t/"));
        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(FULL_LEADERBOARD_ROWS)
        );
        return !rows.isEmpty() && !rows.get(0).getText().trim().isEmpty();
    }

    private void dismissCookies() {
        ((JavascriptExecutor) driver).executeScript(BattleshipPage.COOKIES);
    }

    private void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }
}
