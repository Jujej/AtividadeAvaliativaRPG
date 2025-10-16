package rpgstrategybattle.effects;

import rpgstrategybattle.characters.Character;

public class Sangramento extends StatusEffect {
    private int danoPorTurno;

    public Sangramento(int duracao, int danoPorTurno) {
        super("Sangramento", duracao);
        this.danoPorTurno = danoPorTurno;
    }

    @Override
    public void aplicarEfeito(Object alvo) {
        if (alvo instanceof Character c) {
            c.receberDano(danoPorTurno);
        }
    }
}
