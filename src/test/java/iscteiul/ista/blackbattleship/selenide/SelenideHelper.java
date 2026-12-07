package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriverException;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

/**
 * Utilitários partilhados para lidar com banners de cookies tardios e animações
 * em testes Selenide sem bloqueios de 4 segundos por tentativa.
 */
public final class SelenideHelper {

    public static final Duration TIMEOUT = Duration.ofSeconds(20);

    private SelenideHelper() {
    }

    /**
     * Configura o Selenide com estratégia eager para evitar bloqueios em scripts de anúncios.
     */
    public static void configureBrowser() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x1000";
        Configuration.pageLoadStrategy = "eager";
        Configuration.pageLoadTimeout = 60000;
    }

    private static final String DISMISS_CONSENT_SCRIPT = """
            return (function dismiss(root){
              const norm=s=>(s||'').replace(/\\s+/g,' ').trim().toLowerCase();
              const visible=e=>e.getClientRects().length>0 && getComputedStyle(e).visibility!=='hidden';
              const candidates=Array.from(root.querySelectorAll('button,[role="button"],.fc-cta-do-not-consent'));
              const reject=candidates.find(e=>visible(e) && (e.classList.contains('fc-cta-do-not-consent')
                || [norm(e.innerText),norm(e.textContent),norm(e.getAttribute('aria-label'))].some(
                  s=>['do not consent','reject all','disagree','decline','não consentir','rejeitar tudo','recusar tudo','discordo'].includes(s))));
              if(reject){reject.click();return 1;}
              for(const f of root.querySelectorAll('iframe')){try{if(f.contentDocument && dismiss(f.contentDocument))return 1;}catch(e){}}
              return 0;
            })(document);
            """;

    /**
     * Tenta fechar o diálogo de consentimento de cookies caso esteja visível.
     */
    public static void dismissCookies() {
        try {
            executeJavaScript(DISMISS_CONSENT_SCRIPT);
        } catch (WebDriverException ignored) {
        }
    }

    /**
     * Clica num elemento após garantir visibilidade e fechar eventuais popups de cookies.
     *
     * @param element elemento alvo
     */
    public static void safeClick(SelenideElement element) {
        element.shouldBe(visible, TIMEOUT);
        ((JavascriptExecutor) getWebDriver()).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element.toWebElement()
        );
        Wait().withTimeout(TIMEOUT).until(driver -> {
            dismissCookies();
            try {
                element.toWebElement().click();
                return true;
            } catch (UIAssertionError | WebDriverException e) {
                return false;
            }
        });
    }

    /**
     * Preenche um campo de texto garantindo que o elemento está interagível e livre de popups.
     *
     * @param element campo de texto alvo
     * @param value   texto a introduzir
     */
    public static void safeSetValue(SelenideElement element, String value) {
        element.shouldBe(visible, TIMEOUT);
        Wait().withTimeout(TIMEOUT).until(driver -> {
            dismissCookies();
            try {
                var webEl = element.toWebElement();
                webEl.clear();
                webEl.sendKeys(value);
                return true;
            } catch (UIAssertionError | WebDriverException e) {
                return false;
            }
        });
    }
}
