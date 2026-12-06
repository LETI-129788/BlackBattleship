package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import iscteiul.ista.blackbattleship.BattleshipPage;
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
     * Tenta fechar o diálogo de consentimento de cookies caso esteja visível.
     */
    public static void dismissCookies() {
        try {
            executeJavaScript(BattleshipPage.COOKIES);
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
