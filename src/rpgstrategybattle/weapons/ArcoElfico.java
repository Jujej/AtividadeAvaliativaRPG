package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public class ArcoElfico implements Weapon {
    public String getNome() { return "Arco Élfico"; }
    public int getDano() { return 8; }

    public void usar(Character atacante, Character alvo, int danoBase) {
        alvo.receberDano(danoBase);
    }
}
