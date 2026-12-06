package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Teste de aceitação da US11 — Disparar contra uma posição adversária. */
public class UserStoryTest11 {
    private WebDriver driver;
    private UserStory11 page;

    /** Prepara o navegador e inicia uma partida. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory11(driver);
        page.startRobotGame();
    }

    /** Valida o critério de aceitação da User Story. */
    @Test
    public void userStoryTest11() {
        int cell = page.attack();
        assertTrue(cell >= 0, "Deve ser possível disparar contra uma posição válida.");
        assertTrue(page.shotChanged(cell), "O estado da célula deve ser atualizado.");
    }

    /** Fecha o navegador, mesmo que o teste falhe. */
    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
