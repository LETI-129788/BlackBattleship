
package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import io.qameta.allure.SeverityLevel;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;

/**
 * Selenide tests for User Story 5.
 */
@Epic("Battleship")
@Feature("Private games")
class UserStory5SelenideTest {

    @BeforeAll
    static void configureAllure() {
        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );
    }

    @Test
    @Story("Start a private game")
    @Severity(io.qameta.allure.SeverityLevel.CRITICAL)
    @DisplayName("US5 - Start a private game and display the invitation link")
    void startPrivateGameTest() {

        UserStory5SelenidePage page =
                UserStory5SelenidePage.openPage();

        page.startPrivateGame();

        page.enterNickname("Player" + System.currentTimeMillis() % 100000);

        page.verifyInvitationLinkIsVisible();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}
