package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/** Operações comuns da página de batalha naval, reutilizadas pelas quatro User Stories. */
public class BattleshipPage {
    private static final String URL = "https://papergames.io/en/battleship";
    private static final By ROBOT = By.xpath("//span[contains(concat(' ',normalize-space(@class),' '),' front ') and normalize-space(.)='Play vs robot'] | //button[normalize-space(.)='Play vs robot']");
    private static final By NICK = By.cssSelector("app-guest-registration-dialog input");
    private static final By CONFIRM = By.cssSelector("app-guest-registration-dialog .align-items-center > .btn");
    private static final By BOARD = By.cssSelector(".opponent app-battleship-board table");
    private final WebDriver driver;
    private final WebDriverWait wait;
    private String beforeShot;

    /** @param driver navegador usado nos testes */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private Object script(String code, Object... args) {
        return ((JavascriptExecutor) driver).executeScript(code, args);
    }
    private void pause(long ms) {
        try { Thread.sleep(ms); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IllegalStateException(e); }
    }

    private void rejectCookies() {
        script(COOKIES);
        pause(1000);
        script(COOKIES);
    }
    private WebElement visible(By by) {
        return driver.findElements(by).stream().filter(WebElement::isDisplayed).findFirst().orElse(null);
    }

    /** Abre a página, seleciona o robot, trata os cookies e introduz o nickname se necessário. */
    public void startRobotGame() {
        driver.get(URL);
        pause(2500);
        rejectCookies();
        WebElement robot = wait.until(d -> {
            script(COOKIES);
            return visible(ROBOT);
        });
        script("arguments[0].scrollIntoView({block:'center'});", robot);
        wait.until(d -> {
            script(COOKIES);
            try { robot.click(); return true; }
            catch (org.openqa.selenium.ElementClickInterceptedException e) { return false; }
        });
        pause(2500);
        rejectCookies();
        wait.until(d -> {
            script(COOKIES);
            return visible(NICK) != null || visible(BOARD) != null;
        });
        WebElement input = visible(NICK);
        if (input != null) {
            rejectCookies();
            input.clear();
            input.sendKeys("Player129803");
            wait.until(ExpectedConditions.elementToBeClickable(CONFIRM)).click();
        }
        pause(2500);
        rejectCookies();
        wait.until(d -> {
            script(COOKIES);
            return visible(BOARD) != null;
        });
    }

    /** @return verdadeiro se o tabuleiro adversário estiver visível */
    public boolean opponentBoardVisible() {
        return visible(BOARD) != null && driver.getCurrentUrl().contains("/en/r/");
    }

    /** @return verdadeiro se os dois tabuleiros apresentarem 100 posições cada */
    public boolean hasTwoBoards() {
        return wait.until(d -> Boolean.TRUE.equals(script("""
            return Array.from(document.querySelectorAll('app-battleship-board table'))
                .filter(b => b.querySelectorAll('td[class*="cell-"]').length === 100).length >= 2;
            """)));
    }

    /** @return verdadeiro se o tabuleiro próprio apresentar células de navios */
    public boolean fleetVisible() {
        return wait.until(d -> Boolean.TRUE.equals(script("""
            return Array.from(document.querySelectorAll('app-battleship-board'))
              .filter(b=>!b.closest('.opponent')).some(b=>b.querySelectorAll('.ship-cell').length>0);
            """)));
    }

    /** Efetua um disparo, aguardando a alteração real da célula.
     * @return índice da célula atacada, ou -1 se não houver confirmação */
    public int fireShot() {
        beforeShot = null;
        final java.util.Map<Integer, String> attempted = new java.util.LinkedHashMap<>();
        final StringBuilder trace = new StringBuilder();
        final long deadline = System.nanoTime() + Duration.ofSeconds(40).toNanos();
        int lastIndex = -1;
        script(TRACE_EVENTS);
        int[] positions = {44, 55, 33, 66, 45, 54, 22, 77, 34, 65, 43, 56};
        int next = 0;
        while (System.nanoTime() < deadline) {
            int confirmed = confirmedShot(attempted);
            if (confirmed >= 0) return confirmed;
            if (next >= positions.length) {
                pause(500);
                continue;
            }
            script(COOKIES);
            int index = positions[next];
            try {
                WebElement cell = (WebElement) script(AVAILABLE_CELL, index);
                if (cell == null) {
                    // Aguardar se for a vez do robot; saltar uma posição indisponível
                    // apenas quando o tabuleiro estiver ativo.
                    if (Boolean.TRUE.equals(script(BOARD_ACTIVE))) next++;
                    pause(350);
                    continue;
                }
                next++;
                lastIndex = index;
                String snapshot = (String) script(SNAPSHOT_CELL, index);
                if (snapshot == null) continue;
                attempted.put(index, snapshot);
                trace.append("Posicao ").append(index).append(": ");
                // Ação real do WebDriver, com movimento, pausa e pressão/libertação.
                new org.openqa.selenium.interactions.Actions(driver)
                    .moveToElement(cell).pause(Duration.ofMillis(350))
                    .click().perform();
                trace.append("clique nativo; ");
                pause(2200);
                confirmed = confirmedShot(attempted);
                if (confirmed >= 0) return confirmed;

                // Alguns elementos SVG não recebem o evento através do círculo.
                // Tentar o próprio SVG apenas se a posição continuar disponível.
                Object dispatched = script(CLICK_SVG, index);
                trace.append("alternativa SVG=").append(dispatched).append("; ");
                pause(1800);
                confirmed = confirmedShot(attempted);
                if (confirmed >= 0) return confirmed;
                trace.append("sem alteracao confirmada").append(System.lineSeparator());
            } catch (WebDriverException e) {
                trace.append(e.getClass().getSimpleName()).append(": ")
                    .append(e.getMessage()).append(System.lineSeparator());
                pause(500);
            }
        }
        int confirmed = confirmedShot(attempted);
        if (confirmed >= 0) return confirmed;
        String diagnostic = "US11/US12: ultima posicao=" + lastIndex
                + System.lineSeparator() + trace
                + "DOM: " + script(DIAGNOSTIC, lastIndex)
                + System.lineSeparator() + "Eventos: " + script(
                    "return JSON.stringify(window.__bbEvents || []);");
        System.err.println(diagnostic);
        try {
            java.nio.file.Path folder = java.nio.file.Path.of("target", "shot-diagnostics");
            java.nio.file.Files.createDirectories(folder);
            String name = getClass().getSimpleName();
            java.nio.file.Files.writeString(folder.resolve(name + ".txt"), diagnostic);
            if (driver instanceof org.openqa.selenium.TakesScreenshot) {
                byte[] screenshot = ((org.openqa.selenium.TakesScreenshot) driver)
                        .getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
                java.nio.file.Files.write(folder.resolve(name + ".png"), screenshot);
            }
        } catch (java.io.IOException | WebDriverException e) {
            System.err.println("Não foi possível guardar diagnóstico: " + e.getMessage());
        }
        return -1;
    }

    /** Aceita apenas uma posição realmente atacada após uma interação do teste. */
    private int confirmedShot(java.util.Map<Integer, String> attempted) {
        for (java.util.Map.Entry<Integer, String> entry : attempted.entrySet()) {
            if (shotChanged(entry.getKey())) {
                beforeShot = entry.getValue();
                return entry.getKey();
            }
        }
        return -1;
    }

    private static final String BOARD_ACTIVE = """
        const b=document.querySelector('.opponent app-battleship-board');
        return !!(b && !b.closest('.inactive') && !b.querySelector('table.inactive'));
        """;

    private static final String AVAILABLE_CELL = """
        const b=document.querySelector('.opponent app-battleship-board');
        if(!b || b.closest('.inactive') || b.querySelector('table.inactive')) return null;
        const c=b.querySelectorAll('td[class*="cell-"]')[Number(arguments[0])];
        if(!c || !c.classList.contains('null') || !c.querySelector('svg.intersection:not(.no-hit)')) return null;
        c.scrollIntoView({block:'center',inline:'center'});
        const r=c.getBoundingClientRect();
        const hit=document.elementFromPoint(r.left+r.width/2,r.top+r.height/2);
        return hit && c.contains(hit) ? c : null;
        """;

    private static final String SNAPSHOT_CELL = """
        const b=document.querySelector('.opponent app-battleship-board');
        const c=b && b.querySelectorAll('td[class*="cell-"]')[Number(arguments[0])];
        return c && c.classList.contains('null') ?
            c.innerHTML+getComputedStyle(c).backgroundColor+getComputedStyle(c).color : null;
        """;

    private static final String CLICK_SVG = """
        const b=document.querySelector('.opponent app-battleship-board');
        if(!b || b.closest('.inactive') || b.querySelector('table.inactive')) return false;
        const c=b.querySelectorAll('td[class*="cell-"]')[Number(arguments[0])];
        if(!c || !c.classList.contains('null')) return false;
        const svg=c.querySelector('svg.intersection:not(.no-hit)');
        if(!svg) return false;
        const r=svg.getBoundingClientRect();
        const x=r.left+r.width/2, y=r.top+r.height/2;
        const hit=document.elementFromPoint(x,y);
        if(!hit || !c.contains(hit)) return false;
        svg.dispatchEvent(new MouseEvent('click',{bubbles:true,cancelable:true,
            composed:true,view:window,clientX:x,clientY:y,button:0}));
        return true;
        """;

    private static final String TRACE_EVENTS = """
        window.__bbEvents=[];
        for(const type of ['pointerdown','pointerup','mousedown','mouseup','click']) {
            document.addEventListener(type, e=>{
                const target=e.target;
                const cell=target.closest && target.closest('.opponent td[class*="cell-"]');
                if(!cell) return;
                window.__bbEvents.push({type:e.type,cell:cell.className,
                    target:target.tagName, trusted:e.isTrusted,
                    x:e.clientX,y:e.clientY});
            },true);
        }
        """;

    private static final String DIAGNOSTIC = """
        const b=document.querySelector('.opponent app-battleship-board');
        if(!b) return 'Tabuleiro adversário não encontrado';
        const cells=Array.from(b.querySelectorAll('td[class*="cell-"]'));
        const c=cells[Number(arguments[0])];
        const r=c && c.getBoundingClientRect();
        const hit=r && document.elementFromPoint(r.left+r.width/2,r.top+r.height/2);
        return JSON.stringify({boardClass:b.className,tableClass:b.querySelector('table')?.className,
            inactive:!!b.closest('.inactive'),cells:cells.length,untouched:cells.filter(e=>e.classList.contains('null')).length,
            sample:cells.slice(0,3).map(e=>e.outerHTML.slice(0,1000)),selected:c?.outerHTML.slice(0,1500),
            elementAtPoint:hit?.outerHTML.slice(0,500)});
        """;

    /** @param index índice da posição adversária
     * @return verdadeiro quando a posição deixou de estar por atacar */
    public boolean shotChanged(int index) {
        return index >= 0 && ((Number) script(CHANGED, index)).intValue() == 1;
    }

    /** @param index índice da posição atacada
     * @return verdadeiro se a posição atacada continua visível com o estado atualizado */
    public boolean shotResultVisible(int index) {
        if (index < 0 || !shotChanged(index)) return false;
        if (beforeShot == null) return false;
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(8)).until(
                d -> Boolean.TRUE.equals(script(RESULT, index, beforeShot)));
        } catch (org.openqa.selenium.TimeoutException e) {
            System.err.println("US12 resultado: " + script(DIAGNOSTIC, index));
            return false;
        }
    }

    public static final String RESULT = """
        const b=document.querySelector('.opponent app-battleship-board');
        const c=b && Array.from(b.querySelectorAll('td[class*="cell-"]'))[Number(arguments[0])];
        if(!c || c.classList.contains('null')) return false;
        c.scrollIntoView({block:'nearest',inline:'nearest'});
        const r=c.getBoundingClientRect();
        const appearance=c.innerHTML+getComputedStyle(c).backgroundColor+getComputedStyle(c).color;
        return r.width>0 && r.height>0 && getComputedStyle(c).visibility!=='hidden' && appearance !== arguments[1];
        """;

    public static final String COOKIES = """
return (function dismiss(root){   const norm=s=>(s||'').replace(/\\s+/g,' ').trim().toLowerCase();   const visible=e=>e.getClientRects().length>0 && getComputedStyle(e).visibility!=='hidden';   const candidates=Array.from(root.querySelectorAll('button,[role="button"],.fc-cta-do-not-consent'));   const reject=candidates.find(e=>visible(e) && (e.classList.contains('fc-cta-do-not-consent') || [norm(e.innerText),norm(e.textContent),norm(e.getAttribute('aria-label'))].some(s=>['do not consent','reject all','não consentir','rejeitar tudo','recusar tudo'].includes(s))));   if(reject){reject.click();return 1;}   for(const f of root.querySelectorAll('iframe')){try{if(f.contentDocument && dismiss(f.contentDocument))return 1;}catch(e){}}   return 0; })(document);
""";
    public static final String FIRE = """
const board=document.querySelector('.opponent app-battleship-board');
if(!board || board.closest('.inactive') || board.querySelector('table.inactive')) return -1;
const cells=Array.from(board.querySelectorAll('td[class*="cell-"]'));
const untouched=c=>c.classList.contains('null');
const available=c=>untouched(c) && c.getClientRects().length>0 && !c.closest('.inactive');
const fire=c=>{
  const svg=c.querySelector('svg.intersection:not(.no-hit)');
  const target=svg || c;
  target.scrollIntoView({block:'nearest',inline:'nearest'});
  const r=target.getBoundingClientRect();
  const x=r.left+r.width/2,y=r.top+r.height/2;
  const hit=document.elementFromPoint(x,y);
  const el=hit && target.contains(hit) ? hit : target;
  el.dispatchEvent(new MouseEvent('click',{bubbles:true,cancelable:true,composed:true,view:window,clientX:x,clientY:y,button:0}));
};
const previous=Number(arguments[0]);
if(previous>=0){
  const c=cells[previous];
  if(c && available(c)) fire(c);
  return previous;
}
const idx=cells.findIndex(available);
if(idx>=0) {
  const c=cells[idx];
  window.__bbBeforeShot=c.innerHTML+getComputedStyle(c).backgroundColor+getComputedStyle(c).color;
  fire(c);
}
return idx;
""";
    public static final String CHANGED = """
const b=document.querySelector('.opponent app-battleship-board');
const c=b && Array.from(b.querySelectorAll('td[class*="cell-"]'))[Number(arguments[0])];
return c && !c.classList.contains('null') ? 1 : 0;
""";
}
