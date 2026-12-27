
package com.example.atla;

import java.util.ArrayList;

public class Enemy {
    private String name;
    private int health;
    private int maxHealth;
    private int attack;
    private int damage;
    private int defense;
    private int rewardMoney;
    private int energy;
    private int money;

    private boolean isdefeated;

    private ArrayList<String> moves = new ArrayList<>();
    private ArrayList<Item> inventory = new ArrayList<>();

    private String bending;

    public Enemy(String name, int health, int attack, int defense, int rewardMoney, int energy, String bending, int money) {

        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
        this.defense = defense;
        this.rewardMoney = rewardMoney;
        this.energy = energy;
        this.bending = bending;
        this.money = money;


        if (bending.equals("Fire")) {
            moves.add("Fire Blast");
            moves.add("Fire Sword Strike");
        } else if (bending.equals("Earth")) {
            moves.add("Earth Stampede");
            moves.add("Earth Blast");
        } else if (bending.equals("Water")) {
            moves.add("Ice Pierce");
            moves.add("Water Whip");
        } else if (bending.equals("Air")) {
            moves.add("Wind Breath");
            moves.add("Wind Blast");
        }
    }

    ///GETTERS////////////////////////

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getRewardMoney() {
        return rewardMoney;
    }

    public int getEnergy() {
        return energy;
    }

    public String getBending() {
        return bending;
    }

    public int getMoney() {
        return money;
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public String getMovesTOUse(int index) {
        if (index < 0 || index >= moves.size()) {
            return moves.get(0);
        }
        return moves.get(index);
    }

    public ArrayList<String> getMoves() {
        return moves;
    }

    ///END OF GETTERS////////////////////////

    ///SETTERS////////////////////////
    public void setHealth(int amount) {
        health += amount;

        if (health > maxHealth) {
            health = maxHealth;
        }

        if (health < 0) {
            health = 0;
        }
    }


    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefence(int defense) {
        this.defense = defense;
    }


    public void increaseAttack(int amount) {
        attack += amount;
    }

    public void increaseDefence(int amount) {
        defense += amount;
    }

    public void setEnergy(int amount) {
        energy += amount;

        if (energy < 0) {
            energy = 0;
        }

        if (energy > 150) {
            energy = 150;
        }
    }

    public void setMoney(int amount) {
        money += amount;

        if (money < 0) {
            money = 0;
        }
    }

    public void setRewardMoney(int amount) {
        rewardMoney = amount;
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void removeItem(Item item) {
        inventory.remove(item);
    }

    ///END OF SETTERS////////////////////////


}
