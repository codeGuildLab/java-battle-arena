package service;

import model.Creature;
import util.ElementType;

public class DamageCalculator {
    private double increasedDamage;

    public double getIncreasedDamage(){
        return increasedDamage;
    }
    public int calculateDamage(Creature attack, Creature defense){
         int damage = (int) ((attack.getAttack() - defense.getDefense() / 2.0) * elementalMultiplier(attack.getElement(), defense.getElement()));
            if(damage < 1){
             return 1;
            }
         return damage;
    }
    public double elementalMultiplier(ElementType attacker, ElementType defense){
        if(attacker == ElementType.FIRE && defense == ElementType.GRASS ||
                attacker == ElementType.WATER && defense == ElementType.FIRE ||
                attacker == ElementType.GRASS && defense == ElementType.WATER){
            return increasedDamage = 2.0;

        }else if(attacker == ElementType.GRASS && defense == ElementType.FIRE ||
                attacker == ElementType.FIRE && defense == ElementType.WATER ||
                attacker == ElementType.WATER && defense == ElementType.GRASS){
            return increasedDamage = 0.5;
        }else{
            return increasedDamage = 1.0;
        }
    }

}