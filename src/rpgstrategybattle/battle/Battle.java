package rpgstrategybattle.battle;

import rpgstrategybattle.characters.Character;
import java.util.Random;

public class Battle {
    private Character[] timeA;
    private Character[] timeB;
    private Random random = new Random();

    public Battle(Character[] timeA, Character[] timeB) {
        this.timeA = timeA;
        this.timeB = timeB;
    }

    public void iniciar() {
        System.out.println("\n=== BATALHA INICIADA ===\n");

        int turno = 1;
        while (equipesVivas()) {
            System.out.println("------ TURNO " + turno + " ------");
            executarTurno(timeA, timeB);
            executarTurno(timeB, timeA);
            turno++;
        }

        System.out.println("\n=== FIM DA BATALHA ===");
        System.out.println(timeVivo(timeA) ? "Equipe A venceu!" : "Equipe B venceu!");
    }

    private void executarTurno(Character[] atacantes, Character[] defensores) {
        for (Character atacante : atacantes) {
            if (!atacante.estaVivo()) continue;

            Character alvo = escolherAlvo(defensores);
            if (alvo == null) continue;

            atacante.atacar(alvo);

            if (!alvo.estaVivo()) {
                System.out.println(alvo.getNome() + " foi derrotado!");
            }
        }
    }

    private Character escolherAlvo(Character[] grupo) {
        Character[] vivos = java.util.Arrays.stream(grupo)
            .filter(Character::estaVivo)
            .toArray(Character[]::new);
        if (vivos.length == 0) return null;
        return vivos[random.nextInt(vivos.length)];
    }

    private boolean equipesVivas() {
        return timeVivo(timeA) && timeVivo(timeB);
    }

    private boolean timeVivo(Character[] time) {
        for (Character c : time) if (c.estaVivo()) return true;
        return false;
    }
}
