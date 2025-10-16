package rpgstrategybattle.effects;

public abstract class StatusEffect {
    protected String nome;
    protected int duracao;

    public StatusEffect(String nome, int duracao) {
        this.nome = nome;
        this.duracao = duracao;
    }

    public String getNome() { return nome; }
    public abstract void aplicarEfeito(Object alvo);
}
