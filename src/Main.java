import model.Creature;
import service.DamageCalculator;
import util.ElementType;
import service.BattleEngine;

public class Main {
    public static void main(String[] args) {
        Creature pokemon1 = new Creature("Charmander",ElementType.FIRE, 18,240,80,100,70);
        Creature pokemon2 = new Creature("Bulbasaur", ElementType.GRASS, 20, 210,140,101,80);

        BattleEngine batalha = new BattleEngine();

        batalha.Battle(pokemon1, pokemon2);


    }


}