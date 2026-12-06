package iscteiul.ista.blackbattleship;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;

/** Page Object da US12: observar o resultado visual de um ataque contra o robot. */
public class UserStory12 extends BattleshipPage {
    private final WebDriver browser;
    private final Set<Integer> attacked = new LinkedHashSet<>();
    private int confirmedIndex = -1;
    private String confirmedResult;

    /** @param driver navegador do cenário */
    public UserStory12(WebDriver driver) {
        super(driver);
        this.browser = driver;
    }

    private Object execute(String js, Object... args) {
        return ((JavascriptExecutor) browser).executeScript(js, args);
    }

    /** Dispara contra uma posição disponível e aguarda um marcador de acerto ou falha.
     * @return índice de uma posição atacada com resultado confirmado, ou -1 */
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
                pauseBriefly();
                continue;
            }
            int index = positions[next];
            try {
                execute(BattleshipPage.COOKIES);
                Number status = (Number) execute(CLICK_CELL, index);
                if (status.intValue() == -1) {
                    pauseBriefly();
                    continue;
                }
                next++;
                if (status.intValue() != 1) continue;
                attacked.add(index);
                trace.append("Clique TD em ").append(index).append('\n');
                try {
                    new WebDriverWait(browser, Duration.ofSeconds(5)).until(d -> findConfirmed());
                    return confirmedIndex;
                } catch (TimeoutException e) {
                    trace.append("Sem marcador confirmado apos 5 segundos\n");
                }
            } catch (WebDriverException e) {
                trace.append(e.getClass().getSimpleName()).append(':').append(e.getMessage()).append('\n');
                pauseBriefly();
            }
        }
        if (findConfirmed()) return confirmedIndex;
        saveDiagnostic(trace.toString());
        return -1;
    }

    private boolean findConfirmed() {
        for (int index : attacked) {
            String result = (String) execute(READ_RESULT, index, false);
            if (result != null) {
                confirmedIndex = index;
                confirmedResult = result;
                return true;
            }
        }
        return false;
    }

    /** @param cell índice retornado por attack()
     * @return verdadeiro se o indicador de acerto ou falha estiver visível nessa posição */
    public boolean resultVisible(int cell) {
        if (cell < 0 || cell != confirmedIndex || confirmedResult == null) return false;
        try {
            String shown = new WebDriverWait(browser, Duration.ofSeconds(10)).until(
                    d -> (String) execute(READ_RESULT, cell, true));
            System.out.println("US12: posicao " + cell + " - " + shown);
            return confirmedResult.equals(shown);
        } catch (TimeoutException e) {
            saveDiagnostic("O indicador de " + confirmedResult + " deixou de estar visivel na posicao " + cell);
            return false;
        }
    }

    private void pauseBriefly() {
        try { Thread.sleep(350); }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    // O diagnóstico anterior mostrou que o clique nativo tinha como alvo um circle
    // do SVG. Aqui acionamos o elemento TD da posição, sem modificar o estado do jogo.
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

    private void saveDiagnostic(String trace) {
        try {
            String cells = (String) execute("""
                const b=document.querySelector('.opponent app-battleship-board table');
                return JSON.stringify(b ? Array.from(b.querySelectorAll('td[class*="cell-"]')).map(c=>c.outerHTML) : []);
                """);
            java.nio.file.Path folder = java.nio.file.Path.of("target", "shot-diagnostics");
            java.nio.file.Files.createDirectories(folder);
            java.nio.file.Files.writeString(folder.resolve("UserStory12.txt"), trace + "\nPosicoes atacadas: " + attacked + "\nDOM completo: " + cells);
            if (browser instanceof org.openqa.selenium.TakesScreenshot) {
                java.nio.file.Files.write(folder.resolve("UserStory12.png"),
                    ((org.openqa.selenium.TakesScreenshot) browser).getScreenshotAs(org.openqa.selenium.OutputType.BYTES));
            }
            System.err.println(trace);
        } catch (java.io.IOException | WebDriverException e) {
            System.err.println("Falha ao guardar diagnostico: " + e.getMessage());
        }
    }
}
