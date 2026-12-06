package iscteiul.ista.blackbattleship.selenide;

import iscteiul.ista.blackbattleship.selenide.pages.UserStory11SelenidePage;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação com Selenide da US11. */
@Epic("Battleship")
@Feature("Partida contra o robot")
public class UserStory11SelenideTest {
    @BeforeAll
    static void configureAllure() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1440x1000";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(true));
    }

    /** Valida o critério de aceitação. */
    @Test
    @Story("US11 — Disparar contra uma posição adversária")
    @DisplayName("US11 - Disparar contra uma posição adversária")
    void userStoryTest11() {
        UserStory11SelenidePage page = UserStory11SelenidePage.openPage();
        int cell = page.attack();
        assertTrue(cell >= 0, "O disparo deve ser confirmado.");
        assertTrue(page.shotChanged(cell), "O ataque deve produzir um marcador de acerto ou falha.");
    }

    @AfterEach
    void tearDown() { closeWebDriver(); }

    @AfterAll
    static void removeListener() { SelenideLogger.removeListener("AllureSelenide"); }
}
