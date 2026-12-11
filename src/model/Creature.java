package model;

import util.ElementType;

public class Creature {
    private  String nome;
    private ElementType element;
    private int level;
    private int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private int speed;
    private boolean favorite;

    public Creature(String nome, ElementType element, int level, int maxHp, int attack, int defense, int speed){
        this.nome = nome;
        this.element = element;
        this.level = level;
        this.maxHp = Math.max(1,maxHp);
        this.currentHp = this.maxHp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;


    }

}
