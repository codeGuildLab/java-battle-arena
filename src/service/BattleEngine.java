package service;

import model.Creature;
import java.util.Random;
import service.DamageCalculator;

public class BattleEngine {

    public void Battle(Creature firstChoice, Creature secondChoice){
        Creature first;
        Creature second;

        if(firstChoice.getSpeed() > secondChoice.getSpeed()){
            first = firstChoice;
            second = secondChoice;
        }else if(secondChoice.getSpeed() > firstChoice.getSpeed()){
            first = secondChoice;
            second = firstChoice;
        }else{
            Random random = new Random();
            if(random.nextBoolean()){
                first = firstChoice;
                second = secondChoice;
            }else{
                first = secondChoice;
                second = firstChoice;
            }
        }
    DamageCalculator arena = new DamageCalculator();

        System.out.println("Pokemon: "+first.getName()+" | Vida: " + first.getMaxHp()+" | Ataque: "+first.getAttack());
        System.out.println("Pokemon: "+second.getName()+" | Vida: " + second.getMaxHp()+" | Ataque: "+second.getAttack());
        System.out.println("--------------INICIO DA BATALHA--------------");
    int turno = 1;
    while (first.isAlive() && second.isAlive()){
        int damageFirst = arena.calculateDamage(first, second);
        second.takeDamage(damageFirst);
        System.out.println("-------------------TURNO "+turno+" -------------------");
        turno++;

        System.out.println(first.getName() + " atacou " + second.getName() + " e causou " + damageFirst + " de dano.");
        System.out.println(second.getName() + " vida atual " + second.getCurrentHp());
            if(!second.isAlive()){
                System.out.println(second.getName() + " foi Derrotado.");
                break;
            }

        int damageSecond = arena.calculateDamage(second, first);
        first.takeDamage(damageSecond);

        System.out.println(second.getName() + " atacou " + first.getName() + " e causou " + damageSecond + " de dano.");
        System.out.println(first.getName() + " vida atual " + first.getCurrentHp());
            if(!first.isAlive()){
                System.out.println(first.getName() + " foi Derrotado.");
                break;
            }

    }
    }
}
