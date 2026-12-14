package model;

import util.ElementType;

public class Creature {
    private  String name;
    private ElementType element;
    private int level;
    private int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private int speed;
    private boolean favorite;

    public Creature(String name, ElementType element, int level, int maxHp, int attack, int defense, int speed) {
        this.name = name;
        this.element = element;
        this.level = level;
        this.maxHp = maxHp;
        this.currentHp = this.maxHp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    public boolean isAlive(){
        if(currentHp > 0){
            return true;
        }else{
        return false;
        }
    }

    public void takeDamage(int amount){
        if(amount < 0) return;
        this.currentHp -= amount;
        if (currentHp < 0){
            this.currentHp = 0;
        }
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public ElementType getElement(){
        return  element;
    }

    public void setElement(ElementType element){
        this.element = element;
    }

    public int getLevel(){
        return level;
    }

    public void setLevel(int level){
        if (level <= 1){
            this.level = 1;
        }else if (level >= 100){
            this.level = 100;
        }else{
            this.level = level;
        }
    }

    public int getMaxHp(){
        return maxHp;
    }

    public void setMaxHp(int maxHp){
        if(maxHp < 1){
            this.maxHp = 1;
        }else{
            this.maxHp = maxHp;
        }
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int currentHp){
        if(currentHp <= 0){
            this.currentHp = 0;
        }else if(currentHp > maxHp){
            this.currentHp = maxHp;
        }else{
            this.currentHp = currentHp;
        }
    }

    public int getAttack(){
        return attack;
    }

    public void setAttack(int attack){
        this.attack = attack;
    }

    public int getDefense(){
        return defense;
    }

    public void setDefense(int defense){
        this.defense = defense;
    }

    public int getSpeed(){
        return speed;
    }

    public void setSpeed(int speed){
        this.speed = speed;
    }
}