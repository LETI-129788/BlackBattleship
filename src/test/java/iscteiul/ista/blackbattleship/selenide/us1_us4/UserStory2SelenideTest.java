package iscteiul.ista.blackbattleship.selenide.us1_us4;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.us1_us4.pages.UserStory2SelenidePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação com Selenide para a US2 — Consultar as regras.
 */
@Epic("Battleship")
@Feature("Configuração inicial e navegação (Nery - 106363)")
public class UserStory2SelenideTest {

    @BeforeAll
    static void configureAllure() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x1000";
        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true)
        );
    }

    /**
     * Valida que as regras da batalha naval estão acessíveis e descrevem tabuleiros, navios e ataques.
     */
    @Test
    @Story("US2 — Consultar as regras")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US2 - Consultar regras e validar conteúdo sobre tabuleiros, navios e ataques")
    void userStoryTest2() {
        UserStory2SelenidePage page = UserStory2SelenidePage.openPage();
        page.scrollToRules();

        assertTrue(
                page.isRulesHeadingVisible(),
                "O título da secção de regras deve estar visível."
        );
        assertTrue(
                page.rulesCoverBoardsShipsAndAttacks(),
                "As regras devem apresentar informação sobre os tabuleiros, navios e ataques."
        );
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @AfterAll
    static void removeListener() {
        SelenideLogger.removeListener("AllureSelenide");
    }
}
