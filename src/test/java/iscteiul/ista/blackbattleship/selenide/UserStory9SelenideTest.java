package iscteiul.ista.blackbattleship.selenide;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory9SelenidePage;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação com Selenide da US9. */
@Epic("Battleship")
@Feature("Partida contra o robot")
public class UserStory9SelenideTest {
    @BeforeAll
    static void configureAllure() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x1000";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(true));
    }

    /** Valida o critério de aceitação. */
    @Test
    @Story("US9 — Iniciar partida contra o robot")
    @DisplayName("US9 - Iniciar partida contra o robot")
    void userStoryTest9() {
        UserStory9SelenidePage page = UserStory9SelenidePage.openPage();
        assertTrue(page.gameStarted(), "A partida contra o robot deve estar disponível.");
    }

    @AfterEach
    void tearDown() { closeWebDriver(); }

    @AfterAll
    static void removeListener() { SelenideLogger.removeListener("AllureSelenide"); }
}
