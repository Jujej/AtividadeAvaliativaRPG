package rpgstrategybattle.effects;

public class Atordoado extends StatusEffect {
    public Atordoado(int duracao) {
        super("Atordoado", duracao);
    }

    @Override
    public void aplicarEfeito(Object alvo) {
        // aqui poderia impedir a ação do alvo no turno
    }
}
