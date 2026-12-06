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
 * Page Object Class para a US1 — Definir nickname.
 * Encapsula a abertura do diálogo de registo de convidado, o preenchimento
 * do nickname e a verificação do nome apresentado na interface do jogo.
 */
public class UserStory1 {

    private static final String URL = "https://papergames.io/en/battleship";
    private static final By PLAY_VS_ROBOT_BTN = By.xpath(
            "//app-game-landing//button[.//span[normalize-space()='Play vs robot']]"
    );
    private static final By NICKNAME_INPUT = By.cssSelector(
            "app-guest-registration-dialog input[formcontrolname='username']"
    );
    private static final By CONTINUE_BTN = By.cssSelector(
            "app-guest-registration-dialog button[type='submit']"
    );
    private static final By PROFILE_NICKNAME = By.cssSelector(
            "span[appprofileopener].text-truncate"
    );
    private static final By SIDEBAR_NICKNAME = By.cssSelector(
            "app-user-menu .name-credit .text-truncate"
    );

    private final WebDriver driver;
    private final WebDriverWait wait;

    /**
     * Inicializa o Page Object para a US1.
     *
     * @param driver instância do WebDriver utilizada no teste
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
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
     * Inicia o fluxo de definição de nickname clicando no botão "Play vs robot",
     * preenchendo o campo de nickname e submetendo o formulário.
     *
     * @param nickname nome de jogador a definir
     */
    public void defineNickname(String nickname) {
        WebElement robotBtn = wait.until(d -> {
            dismissCookies();
            return visibleElement(PLAY_VS_ROBOT_BTN);
        });
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", robotBtn
        );
        wait.until(d -> {
            dismissCookies();
            try {
                robotBtn.click();
                return true;
            } catch (ElementClickInterceptedException e) {
                return false;
            }
        });

        pause(1500);
        dismissCookies();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
        input.clear();
        input.sendKeys(nickname);

        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(CONTINUE_BTN));
        submit.click();

        pause(2000);
        dismissCookies();
    }

    /**
     * Obtém o nickname apresentado na interface após a submissão.
     *
     * @return texto do nickname apresentado no cabeçalho da sala ou no menu lateral
     */
    public String getDisplayedNickname() {
        WebElement nickElement = wait.until(d -> {
            WebElement inRoom = visibleElement(PROFILE_NICKNAME);
            if (inRoom != null && !inRoom.getText().trim().isEmpty()) {
                return inRoom;
            }
            WebElement inSidebar = visibleElement(SIDEBAR_NICKNAME);
            if (inSidebar != null && !inSidebar.getText().trim().isEmpty()) {
                return inSidebar;
            }
            return null;
        });
        return nickElement.getText().trim();
    }

    private void dismissCookies() {
        ((JavascriptExecutor) driver).executeScript(BattleshipPage.COOKIES);
    }

    private WebElement visibleElement(By locator) {
        return driver.findElements(locator).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null);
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
