package rpgstrategybattle.characters;

import rpgstrategybattle.effects.Atordoado;

public class Arqueiro extends Character {
    public Arqueiro(String nome) {
        super(nome, 80, 15);
    }

    @Override
    public void atacar(Character alvo) {
        super.atacar(alvo);
        if (Math.random() < 0.25) {
            alvo.aplicarEfeito(new Atordoado(1));
        }
    }
}
