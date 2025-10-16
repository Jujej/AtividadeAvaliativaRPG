package rpgstrategybattle.characters;

import rpgstrategybattle.weapons.Weapon;
import rpgstrategybattle.effects.StatusEffect;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Character {
    protected String nome;
    protected int vida;
    protected int ataque;
    protected Weapon arma;
    protected List<StatusEffect> efeitos = new ArrayList<>();
    protected Random random = new Random();

    public Character(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void equiparArma(Weapon novaArma) {
        this.arma = novaArma;
        System.out.println(nome + " equipou " + arma.getNome());
    }

    public void atacar(Character alvo) {
        if (arma == null) {
            System.out.println(nome + " tentou atacar, mas está desarmado!");
            return;
        }

        int danoBase = ataque + arma.getDano();
        boolean critico = random.nextDouble() < 0.15;
        if (critico) danoBase *= 1.5;

        System.out.println(nome + " ataca " + alvo.getNome() + " com " + arma.getNome() +
                           (critico ? " (CRÍTICO!)" : ""));
        arma.usar(this, alvo, danoBase);
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) vida = 0;
        System.out.println(nome + " recebeu " + dano + " de dano. (HP: " + vida + ")");
    }

    public boolean estaVivo() { return vida > 0; }
    public String getNome() { return nome; }
    public int getVida() { return vida; }

    public void aplicarEfeito(StatusEffect efeito) {
        efeitos.add(efeito);
        System.out.println(nome + " sofreu o efeito: " + efeito.getNome());
    }
}
