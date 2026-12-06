package iscteiul.ista.blackbattleship.selenide.pages;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da US10 — Visualizar a frota e o tabuleiro. */
public class UserStory10SelenidePage extends IaraSelenidePage {
    /** @return objeto da página inicializado com Page Factory. */
    public static UserStory10SelenidePage openPage() {
        open(URL);
        UserStory10SelenidePage result = page(UserStory10SelenidePage.class);
        result.startRobotGame();
        return result;
    }
}
