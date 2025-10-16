package rpgstrategybattle.effects;

import rpgstrategybattle.characters.Character;

public class Queimadura extends StatusEffect {
    private int danoPorTurno;

    public Queimadura(int duracao, int danoPorTurno) {
        super("Queimadura", duracao);
        this.danoPorTurno = danoPorTurno;
    }

    @Override
    public void aplicarEfeito(Object alvo) {
        if (alvo instanceof Character c) {
            c.receberDano(danoPorTurno);
        }
    }
}
