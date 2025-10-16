package rpgstrategybattle.characters;

import rpgstrategybattle.effects.Atordoado;

public class Paladino extends Character {
    public Paladino(String nome) {
        super(nome, 110, 18);
    }

    @Override
    public void atacar(Character alvo) {
        super.atacar(alvo);
        if (Math.random() < 0.4) {
            alvo.aplicarEfeito(new Atordoado(1));
        }
    }
}
