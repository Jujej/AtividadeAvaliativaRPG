package rpgstrategybattle.characters;

import rpgstrategybattle.effects.Queimadura;

public class Mago extends Character {
    public Mago(String nome) {
        super(nome, 70, 25);
    }

    @Override
    public void atacar(Character alvo) {
        super.atacar(alvo);
        alvo.aplicarEfeito(new Queimadura(2, 7));
    }
}
