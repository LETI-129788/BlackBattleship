package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.WebDriverRunner.closeWebDriver;

@Epic("Battleship")
@Feature("Private games")
class UserStory6SelenideTest {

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
    @Story("Verify invitation link availability")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US6 - Verify that the invitation link is available")
    void verifyInvitationLinkTest() {

        UserStory6SelenidePage page =
                UserStory6SelenidePage.openPage();

        page.createPrivateGame();
        page.enterNickname("Player" + System.currentTimeMillis() % 100000);

        Assertions.assertFalse(
                page.getInvitationLinkText().trim().isEmpty(),
                "The invitation link should not be empty"
        );
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}