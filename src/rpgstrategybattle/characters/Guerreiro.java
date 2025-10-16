package rpgstrategybattle.characters;

import rpgstrategybattle.effects.Sangramento;

public class Guerreiro extends Character {
    public Guerreiro(String nome) {
        super(nome, 100, 20);
    }

    @Override
    public void atacar(Character alvo) {
        super.atacar(alvo);
        if (Math.random() < 0.3) {
            alvo.aplicarEfeito(new Sangramento(2, 5));
        }
    }
}
