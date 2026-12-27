
package com.example.atla;

public class Item {
    private String name;
    private String description;

    private int price;
    private int healingAmount;
    private int energyAmount;
    private int attackBonus;
    private int defenseBonus;
    private int levelChange;

    public Item(String name, String description, int price, int healingAmount, int energyAmount, int attackBonus, int defenseBonus, int levelChange) {

        this.name = name;
        this.description = description;
        this.price = price;
        this.healingAmount = healingAmount;
        this.energyAmount = energyAmount;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.levelChange = levelChange;
    }

    ///GETTERS////////////////////////
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getPrice() {
        return price;
    }

    public int getHealingAmount() {
        return healingAmount;
    }

    public int getEnergyAmount() {
        return energyAmount;
    }

    public int getAttackBonus() {
        return attackBonus;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    public int getLevelChange() {
        return levelChange;
    }
    ///END OF GETTERS////////////////////////


    public void use(Character player) {
        player.setHealth(healingAmount);
        player.setEnergy(energyAmount);
        player.increaseAttack(attackBonus);
        player.increaseDefence(defenseBonus);

        if (levelChange > 0) {
            player.setLevel(levelChange);
        }
    }


    public void useEnemy(Enemy enemy) {
        enemy.setHealth(healingAmount);
        enemy.setEnergy(energyAmount);
        enemy.increaseAttack(attackBonus);
        enemy.increaseDefence(defenseBonus);
    }
}
