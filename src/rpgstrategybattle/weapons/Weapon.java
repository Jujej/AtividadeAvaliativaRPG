package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public interface Weapon {
    String getNome();
    int getDano();
    void usar(Character atacante, Character alvo, int danoBase);
}
