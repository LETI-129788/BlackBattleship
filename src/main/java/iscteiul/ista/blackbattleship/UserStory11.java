package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/** Page Object da US11 — Disparar contra uma posição adversária. */
public class UserStory11 extends BattleshipPage {
    /** @param driver navegador usado no cenário */
    public UserStory11(WebDriver driver) { super(driver); }

    /** @return índice da célula cujo ataque foi confirmado */
    public int attack() { return fireShot(); }
}
