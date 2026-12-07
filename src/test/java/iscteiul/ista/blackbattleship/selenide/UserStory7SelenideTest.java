package iscteiul.ista.blackbattleship.selenide;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static com.codeborne.selenide.Selenide.page;

import static com.codeborne.selenide.WebDriverRunner.*;

@Epic("Battleship")
@Feature("Invitation links")
class UserStory7SelenideTest {

    private WebDriver creatorDriver;
    private WebDriver friendDriver;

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
    @Story("A friend joins a private game")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("US7 - A friend joins a private game through an invitation")
    void friendJoinsPrivateGameTest() {

        // First player creates the private game
        UserStory7SelenidePage creatorPage =
                UserStory7SelenidePage.openGamePage();

        creatorDriver = getWebDriver();

        creatorPage.createPrivateGame();
        creatorPage.enterNickname("Creator" + System.currentTimeMillis() % 100000);

        String invitationUrl = creatorPage.getInvitationLink();

        Assertions.assertTrue(
                invitationUrl.startsWith("http"),
                "A valid invitation link should be generated"
        );

        // Second player opens a separate browser session
        ChromeOptions friendOptions = new ChromeOptions();
        friendOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
        friendDriver = new ChromeDriver(friendOptions);
        setWebDriver(friendDriver);

        UserStory7SelenidePage friendPage =
                page(UserStory7SelenidePage.class);;

        friendPage.openInvitation(invitationUrl);
        friendPage.enterNickname("Friend" + System.currentTimeMillis() % 100000);

        Assertions.assertTrue(
                friendPage.isGamePageOpen(),
                "The friend should enter the creator's game"
        );
    }

    @AfterEach
    void tearDown() {
        if (friendDriver != null) {
            friendDriver.quit();
        }

        if (creatorDriver != null) {
            creatorDriver.quit();
        }
    }
}