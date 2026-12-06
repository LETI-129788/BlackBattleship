package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação da US9 — Iniciar partida contra o robot. */
public class UserStoryTest9 {
    private WebDriver driver;
    private UserStory9 page;

    /** Prepara o navegador e inicia uma partida. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory9(driver);
        page.startRobotGame();
    }

    /** Valida o critério de aceitação da User Story. */
    @Test
    public void userStoryTest9() {
        assertTrue(page.gameStarted(), "O tabuleiro adversário deve estar visível.");
    }

    /** Fecha o navegador, mesmo que o teste falhe. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
