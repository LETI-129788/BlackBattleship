package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US2 — Consultar as regras.
 * Valida que as regras da batalha naval estão acessíveis e apresentam
 * informação sobre os tabuleiros, navios e ataques.
 */
public class UserStoryTest2 {

    private WebDriver driver;
    private UserStory2 page;

    /**
     * Inicializa o ChromeDriver maximizado e o Page Object da US2.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory2(driver);
    }

    /**
     * Valida que as regras estão acessíveis e descrevem tabuleiros, navios e ataques.
     */
    @Test
    @DisplayName("US2 - Consultar regras e validar conteúdo sobre tabuleiros, navios e ataques")
    public void userStoryTest2() {
        page.openPage();
        page.navigateToRulesSection();

        assertTrue(
                page.isRulesHeadingVisible(),
                "O título da secção de regras deve estar visível."
        );
        assertTrue(
                page.rulesCoverBoardsShipsAndAttacks(),
                "As regras devem apresentar informação sobre os tabuleiros, navios e ataques."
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
