package iscteiul.ista.blackbattleship.selenide;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory10SelenidePage;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação com Selenide da US10. */
@Epic("Battleship")
@Feature("Partida contra o robot")
public class UserStory10SelenideTest {
    @BeforeAll
    static void configureAllure() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x1000";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(true));
    }

    /** Valida o critério de aceitação. */
    @Test
    @Story("US10 — Visualizar a frota e o tabuleiro")
    @DisplayName("US10 - Visualizar a frota e o tabuleiro")
    void userStoryTest10() {
        UserStory10SelenidePage page = UserStory10SelenidePage.openPage();
        assertTrue(page.hasTwoBoards(), "Devem existir dois tabuleiros de 10x10.");
        assertTrue(page.fleetVisible(), "A frota deve estar presente.");
    }

    @AfterEach
    void tearDown() { closeWebDriver(); }

    @AfterAll
    static void removeListener() { SelenideLogger.removeListener("AllureSelenide"); }
}
