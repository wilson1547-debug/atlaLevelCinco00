
package com.example.atla;

import java.util.ArrayList;

public class Character {
    private String name;

    private int health;
    private int maxHealth;
    private int attack;
    private int defence;
    private int energy;
    private int maxEnergy;
    private int money;
    private int level;

    private ArrayList<String> moves = new ArrayList<>();
    private ArrayList<Item> inventory = new ArrayList<>();
    private ArrayList<String> unlockedElements = new ArrayList<>();

    public Character(String name, int health, int attack, int defence, int energy, int money) {

        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
        this.defence = defence;
        this.energy = energy;
        this.maxEnergy = energy;
        this.money = money;
        level = 1;
        unlockedElements.add("Air");
        moves.add("Air Blast");
        moves.add("Air Scooter");
        moves.add("Tornado");
        moves.add("Air Shield");
    }

    ///GETTERS////////////////////////////////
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

    public int getDefence() {
        return defence;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getMoney() {
        return money;
    }

    public int getLevel() {
        return level;
    }

    public String getMoves(int index) {
        if (index < 0 || index >= moves.size()) {
            return moves.get(0);
        }
        return moves.get(index);
    }

    public ArrayList<String> getAllMoves() {
        return moves;
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public ArrayList<String> getUnlockedElements() {
        return unlockedElements;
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

    public void setEnergy(int amount) {
        energy += amount;

        if (energy > maxEnergy) {
            energy = maxEnergy;
        }

        if (energy < 0) {
            energy = 0;
        }
    }


    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDefence(int defence) {
        this.defence = defence;
    }


    public void increaseAttack(int amount) {
        attack += amount;
    }

    public void increaseDefence(int amount) {
        defence += amount;
    }

    public void setMoney(int amount) {
        money += amount;

        if (money < 0) {
            money = 0;
        }
    }


    public void setLevel() {
        level++;
        unlockMoves();
    }

    public void setLevel(int amount) {
        level += amount;
        unlockMoves();
    }


    public void changeLevel(int newLevel) {
        level = newLevel;
        unlockMoves();
    }

    private void unlockMoves() {
        if (level >= 2 && !unlockedElements.contains("Water")) {
            unlockedElements.add("Water");

            moves.add("Water Blast");
            moves.add("Water Board");
            moves.add("Ice Beam");
            moves.add("Ice Wall");
        }

        if (level >= 3 && !unlockedElements.contains("Earth")) {
            unlockedElements.add("Earth");

            moves.add("Earth Blast");
            moves.add("Earth Stampede");
            moves.add("Crystal Puncture");
            moves.add("Mud Domain");
        }

        if (level >= 4 && !unlockedElements.contains("Fire")) {
            unlockedElements.add("Fire");

            moves.add("Fire Blast");
            moves.add("Inferno Rage");
            moves.add("Lightning Beam");
            moves.add("Fire Horizon");
        }
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public void removeItem(Item item) {
        inventory.remove(item);
    }
}
