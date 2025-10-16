package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public class MachadoDeGuerra implements Weapon {
    public String getNome() { return "Machado de Guerra"; }
    public int getDano() { return 15; }

    public void usar(Character atacante, Character alvo, int danoBase) {
        alvo.receberDano(danoBase);
    }
}
