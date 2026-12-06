package iscteiul.ista.blackbattleship.selenide.pages;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da US11 — Disparar contra uma posição adversária. */
public class UserStory11SelenidePage extends IaraSelenidePage {
    /** @return objeto da página inicializado com Page Factory. */
    public static UserStory11SelenidePage openPage() {
        open(URL);
        UserStory11SelenidePage result = page(UserStory11SelenidePage.class);
        result.startRobotGame();
        return result;
    }
}
