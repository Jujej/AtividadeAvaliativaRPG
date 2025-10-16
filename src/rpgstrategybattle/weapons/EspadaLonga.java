package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public class EspadaLonga implements Weapon {
    public String getNome() { return "Espada Longa"; }
    public int getDano() { return 10; }

    public void usar(Character atacante, Character alvo, int danoBase) {
        alvo.receberDano(danoBase);
    }
}
