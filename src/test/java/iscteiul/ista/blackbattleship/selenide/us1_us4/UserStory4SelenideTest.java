package iscteiul.ista.blackbattleship.selenide.us1_us4;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.us1_us4.pages.UserStory4SelenidePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação com Selenide para a US4 — Consultar a classificação.
 */
@Epic("Battleship")
@Feature("Configuração inicial e navegação (Nery - 106363)")
public class UserStory4SelenideTest {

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
     * Valida que a classificação está acessível e apresenta os respetivos dados.
     */
    @Test
    @Story("US4 — Consultar a classificação")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("US4 - Consultar classificação e validar apresentação dos dados")
    void userStoryTest4() {
        UserStory4SelenidePage page = UserStory4SelenidePage.openPage();

        assertTrue(
                page.isHomeLeaderboardVisible(),
                "A secção de classificação na página inicial deve estar visível e apresentar dados."
        );

        page.openFullLeaderboard();

        assertTrue(
                page.hasFullLeaderboardData(),
                "A classificação completa deve estar acessível e apresentar registos de jogadores."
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
