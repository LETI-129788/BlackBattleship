package iscteiul.ista.blackbattleship.selenide.pages;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.BattleshipPage;
import org.openqa.selenium.support.FindBy;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriverException;
import io.qameta.allure.Allure;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

/** Operações comuns dos cenários US9–US12 com Selenide e Page Factory. */
public class IaraSelenidePage {
    protected static final String URL = "https://papergames.io/en/battleship";
    private static final Duration TIMEOUT = Duration.ofSeconds(30);
    @FindBy(xpath = "//span[contains(concat(' ',normalize-space(@class),' '),' front ') and normalize-space(.)='Play vs robot'] | //button[normalize-space(.)='Play vs robot']")
    private SelenideElement robot;
    @FindBy(css = "app-guest-registration-dialog input")
    private SelenideElement nickname;
    @FindBy(css = "app-guest-registration-dialog .align-items-center > .btn")
    private SelenideElement confirm;
    @FindBy(css = ".opponent app-battleship-board table")
    private SelenideElement opponent;
    private final Set<Integer> attacked = new LinkedHashSet<>();
    private int confirmedIndex = -1;
    private String confirmedResult;

    /** Abre a página e inicia uma partida contra o robot. */
    public void startRobotGame() {
        com.codeborne.selenide.WebDriverRunner.getWebDriver().manage().window().maximize();
        rejectCookies();
        robot.shouldBe(visible, TIMEOUT).scrollIntoView(true);
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            return robot.is(clickable);
        });
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            try {
                robot.click();
                return true;
            } catch (org.openqa.selenium.ElementClickInterceptedException e) {
                return false;
            }
        });
        rejectCookies();
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            return nickname.is(visible) || opponent.is(visible);
        });
        if (nickname.is(visible)) {
            rejectCookies();
            nickname.shouldBe(visible, TIMEOUT).setValue("Player129803");
            confirm.shouldBe(clickable, TIMEOUT).click();
        }
        rejectCookies();
        Wait().withTimeout(TIMEOUT).until(driver -> {
            executeJavaScript(BattleshipPage.COOKIES);
            return opponent.is(visible);
        });
        opponent.shouldBe(visible, TIMEOUT);
    }

    private void rejectCookies() {
        sleep(1800);
        executeJavaScript(BattleshipPage.COOKIES);
        sleep(1000);
        executeJavaScript(BattleshipPage.COOKIES);
    }

    /** @return verdadeiro se a partida foi aberta e o tabuleiro está visível. */
    public boolean gameStarted() {
        return opponent.shouldBe(visible, TIMEOUT).isDisplayed() && url().contains("/en/r/");
    }

    /** @return verdadeiro se estão presentes dois tabuleiros de 100 células. */
    public boolean hasTwoBoards() {
        return Wait().withTimeout(TIMEOUT).until(driver -> Boolean.TRUE.equals(executeJavaScript("""
            return Array.from(document.querySelectorAll('app-battleship-board table'))
                .filter(b=>b.querySelectorAll('td[class*="cell-"]').length===100).length>=2;
            """)));
    }

    /** @return verdadeiro se a frota do jogador está presente. */
    public boolean fleetVisible() {
        return Wait().withTimeout(TIMEOUT).until(driver -> Boolean.TRUE.equals(executeJavaScript("""
            return Array.from(document.querySelectorAll('app-battleship-board'))
                .filter(b=>!b.closest('.opponent')).some(b=>b.querySelectorAll('.ship-cell').length>0);
            """)));
    }

    /** Dispara contra uma posição disponível e aguarda um resultado real de ataque.
     * @return índice de uma posição com acerto ou falha confirmados, ou -1 */
    public int attack() {
        attacked.clear();
        confirmedIndex = -1;
        confirmedResult = null;
        int[] positions = {44,55,33,66,45,54,22,77,34,65,43,56,11,88,24,75};
        long deadline = System.nanoTime() + Duration.ofSeconds(55).toNanos();
        int next = 0;
        StringBuilder trace = new StringBuilder();
        while (System.nanoTime() < deadline) {
            if (findConfirmed()) return confirmedIndex;
            if (next >= positions.length) {
                sleep(350);
                continue;
            }
            int index = positions[next];
            try {
                executeJavaScript(BattleshipPage.COOKIES);
                Number status = executeJavaScript(CLICK_CELL, index);
                if (status == null || status.intValue() == -1) {
                    sleep(350);
                    continue;
                }
                next++;
                if (status.intValue() != 1) continue;
                attacked.add(index);
                trace.append("Clique TD em ").append(index).append('\n');
                try {
                    Wait().withTimeout(Duration.ofSeconds(5)).until(driver -> findConfirmed());
                    return confirmedIndex;
                } catch (TimeoutException e) {
                    trace.append("Sem marcador confirmado apos 5 segundos\n");
                }
            } catch (WebDriverException e) {
                trace.append(e.getClass().getSimpleName()).append(':').append(e.getMessage()).append('\n');
                sleep(350);
            }
        }
        if (findConfirmed()) return confirmedIndex;
        saveDiagnostic(trace.toString());
        return -1;
    }

    private boolean findConfirmed() {
        for (int index : attacked) {
            String result = executeJavaScript(READ_RESULT, index, false);
            if (result != null) {
                confirmedIndex = index;
                confirmedResult = result;
                return true;
            }
        }
        return false;
    }

    /** @param index posição atacada
     * @return verdadeiro se a posição apresenta um resultado de ataque confirmado */
    public boolean shotChanged(int index) {
        return index >= 0 && attacked.contains(index) && executeJavaScript(READ_RESULT, index, false) != null;
    }

    /** @param index posição devolvida por attack()
     * @return verdadeiro se o indicador de acerto ou falha está visível nessa posição */
    public boolean resultVisible(int index) {
        if (index < 0 || index != confirmedIndex || confirmedResult == null) return false;
        try {
            String shown = Wait().withTimeout(Duration.ofSeconds(10)).until(
                driver -> (String) executeJavaScript(READ_RESULT, index, true));
            Allure.addAttachment("Resultado do ataque", "Posicao " + index + ": " + shown);
            return confirmedResult.equals(shown);
        } catch (TimeoutException e) {
            saveDiagnostic("O indicador de " + confirmedResult + " deixou de estar visivel na posicao " + index);
            return false;
        }
    }

    private void saveDiagnostic(String trace) {
        String cells = executeJavaScript("""
            const b=document.querySelector('.opponent app-battleship-board table');
            return JSON.stringify(b ? Array.from(b.querySelectorAll('td[class*="cell-"]')).map(c=>c.outerHTML) : []);
            """);
        String details = trace + "\nPosicoes atacadas: " + attacked + "\nDOM: " + cells;
        Allure.addAttachment("Diagnostico do disparo", details);
        try {
            java.nio.file.Path folder = java.nio.file.Path.of("target", "shot-diagnostics");
            java.nio.file.Files.createDirectories(folder);
            String name = getClass().getSimpleName();
            java.nio.file.Files.writeString(folder.resolve(name + ".txt"), details);
            org.openqa.selenium.WebDriver driver = com.codeborne.selenide.WebDriverRunner.getWebDriver();
            if (driver instanceof org.openqa.selenium.TakesScreenshot) {
                java.nio.file.Files.write(folder.resolve(name + ".png"),
                    ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.BYTES));
            }
        } catch (java.io.IOException | WebDriverException e) {
            System.err.println("Falha ao guardar diagnostico: " + e.getMessage());
        }
    }

    private static final String CLICK_CELL = """
        const board = document.querySelector('.opponent app-battleship-board table');
        if (!board || board.closest('.inactive')) return -1;
        const turn = Array.from(document.querySelectorAll('body *'))
          .some(e => e.textContent.trim()==='Attack your opponent!' && e.getClientRects().length>0);
        if (!turn) return -1;
        const cell = board.querySelector('td.cell-'+Math.floor(Number(arguments[0])/10)+'-'+(Number(arguments[0])%10));
        if (!cell || !cell.classList.contains('null') || !cell.querySelector('svg.intersection:not(.no-hit)') || cell.querySelector('.gift,.gift-taken,.hit,.miss')) return 0;
        cell.scrollIntoView({block:'center',inline:'center'});
        const r = cell.getBoundingClientRect();
        const at = document.elementFromPoint(r.left+r.width/2,r.top+r.height/2);
        if (!at || !cell.contains(at)) return 0;
        cell.click();
        return 1;
        """;

    // Indicadores específicos; não aceitar uma mudança de classe genérica nem um prémio.
    private static final String READ_RESULT = """
        const board = document.querySelector('.opponent app-battleship-board table');
        const index = Number(arguments[0]);
        const cell = board && board.querySelector('td.cell-'+Math.floor(index/10)+'-'+(index%10));
        if (!cell) return null;
        if (arguments[1]) cell.scrollIntoView({block:'center',inline:'center'});
        const visible = e => {
          if (!e || !e.getClientRects().length) return false;
          const r=e.getBoundingClientRect(), s=getComputedStyle(e);
          return r.width>0 && r.height>0 && s.display!=='none' && s.visibility!=='hidden' && Number(s.opacity)>0;
        };
        const hit = cell.querySelector('.hit.fire,.hit.skull,.ship-cell.circle-dark');
        if (visible(hit)) return 'ACERTO';
        const miss = cell.matches('.miss') ? cell : cell.querySelector('.miss');
        if (visible(miss)) return 'FALHA';
        const noHit = cell.querySelector('svg.intersection.no-hit');
        if (!cell.classList.contains('null') && !cell.querySelector('.gift,.gift-taken') && visible(noHit)) return 'FALHA';
        return null;
        """;

}
