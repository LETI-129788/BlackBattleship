package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US4 — Consultar a classificação.
 * Valida que a secção de classificação está acessível e apresenta
 * os respetivos dados dos jogadores.
 */
public class UserStoryTest4 {

    private WebDriver driver;
    private UserStory4 page;

    /**
     * Inicializa o ChromeDriver maximizado e o Page Object da US4.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory4(driver);
    }

    /**
     * Valida que a classificação está acessível e apresenta dados de jogadores.
     */
    @Test
    @DisplayName("US4 - Consultar classificação e validar apresentação dos dados")
    public void userStoryTest4() {
        page.openPage();

        assertTrue(
                page.isHomeLeaderboardVisible(),
                "A secção de classificação na página inicial deve estar visível e apresentar dados."
        );

        page.openFullLeaderboard();

        assertTrue(
                page.hasFullLeaderboardData(),
                "A classificação completa deve estar acessível e listar jogadores."
        );
    }

    /**
     * Fecha o navegador após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
