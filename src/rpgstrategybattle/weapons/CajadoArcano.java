package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public class CajadoArcano implements Weapon {
    public String getNome() { return "Cajado Arcano"; }
    public int getDano() { return 12; }

    public void usar(Character atacante, Character alvo, int danoBase) {
        alvo.receberDano(danoBase);
    }
}
