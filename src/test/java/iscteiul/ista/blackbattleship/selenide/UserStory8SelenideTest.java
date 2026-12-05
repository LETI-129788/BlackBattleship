package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;

@Epic("Battleship")
@Feature("Online matchmaking")
class UserStory8SelenideTest {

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
    @Story("Find a random online opponent")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US8 - Start searching for a random online opponent")
    void searchForRandomOpponentTest() {

        UserStory8SelenidePage page =
                UserStory8SelenidePage.openPage();

        page.searchForOnlineOpponent();

        Assertions.assertTrue(
                page.hasEnteredGameRoom(),
                "The player should enter an online game room"
        );
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}