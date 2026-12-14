import model.Creature;
import util.ElementType;

public class Main {
    public static void main(String[] args) {
        Creature pokemon = new Creature("Charmander",ElementType.FIRE, 18,240,150,100,70);

        System.out.println(pokemon.getName());
        pokemon.setName("BOLINHA DE GOLFE");
        System.out.println(pokemon.getName());

        System.out.println(pokemon.getCurrentHp());
        pokemon.takeDamage(150);

        System.out.println(pokemon.getCurrentHp());
        pokemon.takeDamage(250);

        System.out.println(pokemon.getCurrentHp());

        System.out.println(pokemon.isAlive());
    }

}