package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/** Page Object da US10 — Visualizar a frota e o tabuleiro. */
public class UserStory10 extends BattleshipPage {
    /** @param driver navegador usado no cenário */
    public UserStory10(WebDriver driver) { super(driver); }

    /** @return verdadeiro se a frota e os dois tabuleiros estiverem disponíveis */
    public boolean boardsAndFleetReady() { return hasTwoBoards() && fleetVisible(); }
}
