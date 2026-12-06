package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da US1 — Definir nickname.
 * Valida que o nickname escolhido pelo jogador é apresentado corretamente na interface.
 */
public class UserStoryTest1 {

    private WebDriver driver;
    private UserStory1 page;

    /**
     * Inicializa o ChromeDriver maximizado e o Page Object da US1.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory1(driver);
    }

    /**
     * Valida que ao definir o nickname, este fica visível na interface da plataforma.
     */
    @Test
    @DisplayName("US1 - Definir nickname e validar apresentação na interface")
    public void userStoryTest1() {
        String expectedNickname = "Nery106363";
        page.openPage();
        page.defineNickname(expectedNickname);

        assertEquals(
                expectedNickname,
                page.getDisplayedNickname(),
                "O nickname escolhido deve ser apresentado corretamente na interface."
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
