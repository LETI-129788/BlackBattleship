package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação da US12 — Visualizar o resultado de um ataque. */
public class UserStoryTest12 {
    private WebDriver driver;
    private UserStory12 page;

    /** Prepara o navegador e inicia uma partida. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory12(driver);
        page.startRobotGame();
    }

    /** Valida o critério de aceitação da User Story. */
    @Test
    public void userStoryTest12() {
        int cell = page.attack();
        assertTrue(cell >= 0, "O disparo deve ser confirmado.");
        assertTrue(page.resultVisible(cell), "A posição atacada deve apresentar o estado atualizado.");
    }

    /** Fecha o navegador, mesmo que o teste falhe. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
