package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US3 — Escolher o modo de jogo.
 * Valida que a página inicial apresenta as três opções de jogo
 * (contra o robot, com amigos e online) e permite selecionar um modo.
 */
public class UserStoryTest3 {

    private WebDriver driver;
    private UserStory3 page;

    /**
     * Inicializa o ChromeDriver maximizado e o Page Object da US3.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory3(driver);
    }

    /**
     * Valida que os três modos de jogo estão visíveis na página inicial e são selecionáveis.
     */
    @Test
    @DisplayName("US3 - Validar opções de modo de jogo na página inicial e selecionar modo")
    public void userStoryTest3() {
        page.openPage();

        assertTrue(
                page.isPlayWithFriendAvailable(),
                "A opção 'Play with a friend' deve estar disponível na página inicial."
        );
        assertTrue(
                page.isPlayVsRobotAvailable(),
                "A opção 'Play vs robot' deve estar disponível na página inicial."
        );
        assertTrue(
                page.isPlayOnlineAvailable(),
                "A opção 'Play online' deve estar disponível na página inicial."
        );
        assertTrue(
                page.selectPlayOnlineMode(),
                "Deve ser possível selecionar um modo de jogo."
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
