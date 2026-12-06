package iscteiul.ista.blackbattleship.selenide.us1_us4;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide.us1_us4.pages.UserStory1SelenidePage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação com Selenide para a US1 — Definir nickname.
 */
@Epic("Battleship")
@Feature("Configuração inicial e navegação (Nery - 106363)")
public class UserStory1SelenideTest {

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
     * Valida que o nickname escolhido é apresentado na interface após definição.
     */
    @Test
    @Story("US1 — Definir nickname")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US1 - Definir nickname e validar apresentação na interface")
    void userStoryTest1() {
        String expectedNickname = "Nery106363";
        UserStory1SelenidePage page = UserStory1SelenidePage.openPage();
        page.defineNickname(expectedNickname);

        assertEquals(
                expectedNickname,
                page.getDisplayedNickname(),
                "O nickname escolhido deve ser apresentado corretamente na interface."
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
