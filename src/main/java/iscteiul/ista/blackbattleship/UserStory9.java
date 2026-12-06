package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/** Page Object da US9 — Iniciar partida contra o robot. */
public class UserStory9 extends BattleshipPage {
    /** @param driver navegador usado no cenário */
    public UserStory9(WebDriver driver) { super(driver); }

    /** @return verdadeiro se a partida contra o robot estiver disponível */
    public boolean gameStarted() { return opponentBoardVisible(); }
}
