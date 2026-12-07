package iscteiul.ista.blackbattleship.selenide.pages;
import iscteiul.ista.blackbattleship.selenide.SelenideHelper;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da US9 — Iniciar partida contra o robot. */
public class UserStory9SelenidePage extends IaraSelenidePage {
    /** @return objeto da página inicializado com Page Factory. */
    public static UserStory9SelenidePage openPage() {
        SelenideHelper.configureBrowser();
        open(URL);
        UserStory9SelenidePage result = page(UserStory9SelenidePage.class);
        result.startRobotGame();
        return result;
    }
}
