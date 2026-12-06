package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação da US10 — Visualizar a frota e o tabuleiro. */
public class UserStoryTest10 {
    private WebDriver driver;
    private UserStory10 page;

    /** Prepara o navegador e inicia uma partida. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory10(driver);
        page.startRobotGame();
    }

    /** Valida o critério de aceitação da User Story. */
    @Test
    public void userStoryTest10() {
        assertTrue(page.hasTwoBoards(), "Devem existir dois tabuleiros de 10x10.");
        assertTrue(page.fleetVisible(), "A frota do jogador deve estar presente.");
    }

    /** Fecha o navegador, mesmo que o teste falhe. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
