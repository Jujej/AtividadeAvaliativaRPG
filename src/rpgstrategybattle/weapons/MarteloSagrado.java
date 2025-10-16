package rpgstrategybattle.weapons;

import rpgstrategybattle.characters.Character;

public class MarteloSagrado implements Weapon {
    public String getNome() { return "Martelo Sagrado"; }
    public int getDano() { return 14; }

    public void usar(Character atacante, Character alvo, int danoBase) {
        alvo.receberDano(danoBase);
        System.out.println(alvo.getNome() + " foi purificado pela luz sagrada!");
    }
}
