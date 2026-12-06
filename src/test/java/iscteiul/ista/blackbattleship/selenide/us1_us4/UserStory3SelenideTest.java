package iscteiul.ista.blackbattleship.selenide.us1_us4;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.us1_us4.pages.UserStory3SelenidePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação com Selenide para a US3 — Escolher o modo de jogo.
 */
@Epic("Battleship")
@Feature("Configuração inicial e navegação (Nery - 106363)")
public class UserStory3SelenideTest {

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
     * Valida que os modos de jogo contra o robot, com amigos e online estão acessíveis.
     */
    @Test
    @Story("US3 — Escolher o modo de jogo")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US3 - Validar opções de modo de jogo na página inicial e selecionar modo")
    void userStoryTest3() {
        UserStory3SelenidePage page = UserStory3SelenidePage.openPage();

        assertTrue(
                page.areAllGameModesAvailable(),
                "A página inicial deve apresentar as opções para jogar contra o robot, com amigos ou online."
        );
        assertTrue(
                page.selectPlayOnlineMode(),
                "Deve ser possível selecionar o modo de jogo pretendido."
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
