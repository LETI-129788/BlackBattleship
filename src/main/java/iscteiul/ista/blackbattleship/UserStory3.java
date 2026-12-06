package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a US3 — Escolher o modo de jogo.
 * Encapsula a verificação das opções de jogo na página inicial ("Play vs robot",
 * "Play with a friend" e "Play online") e a seleção de um modo.
 */
public class UserStory3 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By PLAY_WITH_FRIEND_BTN = By.xpath(
            "//app-game-landing//div[contains(@class,'area-buttons')]//button[.//span[normalize-space()='Play with a friend']]"
    );
    private static final By PLAY_VS_ROBOT_BTN = By.xpath(
            "//app-game-landing//div[contains(@class,'area-buttons')]//button[.//span[normalize-space()='Play vs robot']]"
    );
    private static final By PLAY_ONLINE_BTN = By.xpath(
            "//app-game-landing//div[contains(@class,'area-buttons')]//button[contains(@class,'btn-secondary') and .//span[normalize-space()='Play online']]"
    );
    private static final By GUEST_DIALOG = By.cssSelector("app-guest-registration-dialog");

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o Page Object para a US3.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory3(WebDriver driver) {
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
     * Verifica se a opção para jogar com amigos está visível e ativa.
     *
     * @return true se "Play with a friend" estiver visível e habilitado
     */
    public boolean isPlayWithFriendAvailable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_WITH_FRIEND_BTN));
        return btn.isDisplayed() && btn.isEnabled();
    }

    /**
     * Verifica se a opção para jogar contra o robot está visível e ativa.
     *
     * @return true se "Play vs robot" estiver visível e habilitado
     */
    public boolean isPlayVsRobotAvailable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_VS_ROBOT_BTN));
        return btn.isDisplayed() && btn.isEnabled();
    }

    /**
     * Verifica se a opção para jogar online está visível e ativa.
     *
     * @return true se "Play online" estiver visível e habilitado
     */
    public boolean isPlayOnlineAvailable() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(PLAY_ONLINE_BTN));
        return btn.isDisplayed() && btn.isEnabled();
    }

    /**
     * Seleciona o modo "Play online" para iniciar a experiência de jogo pretendida.
     *
     * @return true se após clicar no modo escolhido for iniciada a interação seguinte (diálogo ou sala)
     */
    public boolean selectPlayOnlineMode() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(PLAY_ONLINE_BTN));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", btn
        );
        wait.until(d -> {
            dismissCookies();
            try {
                btn.click();
                return true;
            } catch (ElementClickInterceptedException e) {
                return false;
            }
        });
        pause(1500);
        dismissCookies();
        return wait.until(d ->
                !d.findElements(GUEST_DIALOG).isEmpty() || d.getCurrentUrl().contains("/en/")
        );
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
