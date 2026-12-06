package iscteiul.ista.blackbattleship.selenide.pages;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.open;

/** Page Object da US12 — Visualizar o resultado de um ataque. */
public class UserStory12SelenidePage extends IaraSelenidePage {
    /** @return objeto da página inicializado com Page Factory. */
    public static UserStory12SelenidePage openPage() {
        open(URL);
        UserStory12SelenidePage result = page(UserStory12SelenidePage.class);
        result.startRobotGame();
        return result;
    }
}
