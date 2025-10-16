package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public class AdagaSombria implements Weapon {
    public String getNome() { return "Adaga Sombria"; }
    public int getDano() { return 7; }

    public void usar(Character atacante, Character alvo, int danoBase) {
        alvo.receberDano(danoBase + 5); // bônus de dano rápido
    }
}
