package rpgstrategybattle;

import rpgstrategybattle.characters.*;
import rpgstrategybattle.weapons.*;
import rpgstrategybattle.battle.Battle;

public class Main {
    public static void main(String[] args) {
        Guerreiro guerreiro = new Guerreiro("Thorin");
        Arqueiro arqueiro = new Arqueiro("Legolas");
        Mago mago = new Mago("Gandalf");
        Paladino paladino = new Paladino("Uther");

        NPC orc1 = new NPC("Orc", 60, 10);
        NPC troll = new NPC("Troll", 120, 15);

        guerreiro.equiparArma(new EspadaLonga());
        arqueiro.equiparArma(new ArcoElfico());
        mago.equiparArma(new CajadoArcano());
        paladino.equiparArma(new MarteloSagrado());

        Battle batalha = new Battle(
            new Character[] { guerreiro, arqueiro, mago, paladino },
            new Character[] { orc1, troll }
        );

        batalha.iniciar();
    }
}