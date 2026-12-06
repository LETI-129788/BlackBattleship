package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a US2 — Consultar as regras.
 * Encapsula o acesso à secção de regras da batalha naval na página inicial
 * e a validação da presença de informação sobre tabuleiros, navios e ataques.
 */
public class UserStory2 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By RULES_CONTAINER = By.cssSelector("app-game-landing div.cms-content");
    private static final By RULES_HEADING = By.xpath(
            "//div[contains(@class,'cms-content')]//h2[normalize-space()='Rules of Battleship game online']"
    );

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o Page Object para a US2.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /**
     * Abre a página inicial do jogo e fecha o banner de cookies caso apareça.
     */
    public void openPage() {
        driver.get(URL);
        pause(2000);
        ((JavascriptExecutor) driver).executeScript(BattleshipPage.COOKIES);
    }

    /**
     * Desloca a página até à secção das regras para garantir que está visível.
     */
    public void navigateToRulesSection() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(RULES_HEADING));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", heading
        );
        pause(1000);
    }

    /**
     * Verifica se o título das regras está visível na página.
     *
     * @return true se o cabeçalho das regras estiver visível
     */
    public boolean isRulesHeadingVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(RULES_HEADING)).isDisplayed();
    }

    /**
     * Obtém o texto completo da secção de regras.
     *
     * @return texto da secção de regras do jogo
     */
    public String getRulesContentText() {
        WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(RULES_CONTAINER));
        return content.getText();
    }

    /**
     * Verifica se as regras apresentam informação sobre tabuleiros, navios e ataques.
     *
     * @return true se todos os tópicos essenciais estiverem descritos nas regras
     */
    public boolean rulesCoverBoardsShipsAndAttacks() {
        String text = getRulesContentText().toLowerCase();
        boolean hasBoards = text.contains("10x10") || text.contains("grid");
        boolean hasShips = text.contains("ship") || text.contains("fleet");
        boolean hasAttacks = text.contains("shot") || text.contains("hit") || text.contains("miss");
        return hasBoards && hasShips && hasAttacks;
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
