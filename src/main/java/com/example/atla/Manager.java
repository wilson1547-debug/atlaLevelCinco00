
package com.example.atla;

import java.util.ArrayList;

public class Manager {
    private Character player;
    private ArrayList<Enemy> enemies = new ArrayList<>();
    private ArrayList<Enemy> lockedEnemies = new ArrayList<>();
    private ArrayList<Item> store = new ArrayList<>();
    private boolean battleOver = false;
    private boolean shieldActive = false;
    private boolean enemyGuardActive = false;
    private boolean isFighting = false;
    private int enemyMoveNumber;
    private int enemiesDefeated = 0;
    private int currentEnemyIndex = -1;
    private int damageDealt = 0;
    private int damageRecieved = 0;
    private String winner;
    private Item waterCrystal = new Item("Water Crystal", "Restores health and energy", 10, 15, 3, 0, 0, 0);
    private Item fireShard = new Item("Fire Shard", "Increases attack", 15, 2, 5, 5, 0, 0);
    private Item auraGainer = new Item("Aura Stone", "Increases level", 35, 0, 0, 0, 0, 1);

    public Manager() {
        player = new Character("Aang", 100, 15, 5, 100, 50);
        store.add(waterCrystal);
        store.add(fireShard);
        store.add(auraGainer);
        createEnemy();
    }

    public void createEnemy() {
        enemies.clear();
        lockedEnemies.clear();
        enemiesDefeated = 0;
        enemies.add(new Enemy("Zuko", 65, 13, 4, 25, 80, "Fire", 30));
        lockedEnemies.add(new Enemy("Dai Li Agent", 85, 15, 7, 35, 90, "Earth", 40));
        lockedEnemies.add(new Enemy("Azula", 100, 19, 6, 50, 100, "Fire", 50));
        lockedEnemies.add(new Enemy("Fire Lord Ozai", 140, 23, 8, 100, 120, "Fire", 70));
    }
    ///GETTERS//////////////////////////////
    public Character getPlayer() {
        return player;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public ArrayList<Item> getStore() {
        return store;
    }

    public Enemy getCurrentEnemy(int index) {
        if (index < 0 || index >= enemies.size()) {
            return null;
        }
        return enemies.get(index);
    }

    public int getNextEnemyIndex() {
        return enemiesDefeated;
    }

    public int getEnemiesDefeated() {
        return enemiesDefeated;
    }

    public int getCurrentEnemyIndex() {
        return currentEnemyIndex;
    }
    ///GETTERS//////////////////////////////



    public boolean isBattleOver() {
        return battleOver;
    }

    public boolean getisFighting() {
        return isFighting;
    }

    public int getDamageDealt() {
        return damageDealt;
    }

    public int getDamageRecieved() {
        return damageRecieved;
    }

    public int getDamageReceived() {
        return damageRecieved;
    }

    public String getWinner() {
        return winner;
    }

    public int getEnemyMoveNumber() {
        return enemyMoveNumber;
    }
    ///END OF GETTERS//////////////////////////////


    public boolean startBattle(int index) {
        if (isFighting || index != enemiesDefeated || index < 0 || index >= enemies.size()) {
            return false;
        }
        if (player.getHealth() <= 0) {
            return false;
        }
        currentEnemyIndex = index;
        battleOver = false;
        isFighting = true;
        winner = null;
        shieldActive = false;
        enemyGuardActive = false;
        damageDealt = 0;
        damageRecieved = 0;
        enemyMoveNumber = 0;
        Enemy enemy = enemies.get(index);
        if (enemy.getMoney() >= waterCrystal.getPrice() && enemy.getInventory().size() == 0) {
            enemybuyItem(0, index);
        }
        return true;
    }


    public boolean useMove(String moveName, int index) {
        if (!isFighting || battleOver || index != currentEnemyIndex || index < 0 || index >= enemies.size()) {
            return false;
        }

        Enemy enemy = enemies.get(index);
        int energyCost = 0;
        int movePower = 0;
        boolean defensiveMove = false;

        if (moveName.equals("Air Blast")) {
            energyCost = 5;
            movePower = 7;
        } else if (moveName.equals("Air Scooter")) {
            energyCost = 15;
            movePower = 12;
        } else if (moveName.equals("Tornado")) {
            energyCost = 30;
            movePower = 22;
        } else if (moveName.equals("Water Blast")) {
            energyCost = 8;
            movePower = 12;
        } else if (moveName.equals("Water Board")) {
            energyCost = 15;
            movePower = 17;
        } else if (moveName.equals("Ice Beam")) {
            energyCost = 25;
            movePower = 25;
        } else if (moveName.equals("Earth Blast")) {
            energyCost = 10;
            movePower = 15;
        } else if (moveName.equals("Earth Stampede")) {
            energyCost = 20;
            movePower = 23;
        } else if (moveName.equals("Crystal Puncture")) {
            energyCost = 30;
            movePower = 30;
        } else if (moveName.equals("Fire Blast")) {
            energyCost = 10;
            movePower = 17;
        } else if (moveName.equals("Inferno Rage")) {
            energyCost = 25;
            movePower = 28;
        } else if (moveName.equals("Lightning Beam")) {
            energyCost = 35;
            movePower = 38;
        } else if (moveName.equals("Air Shield") || moveName.equals("Ice Wall") || moveName.equals("Mud Domain") || moveName.equals("Fire Horizon")) {
            energyCost = 12;
            defensiveMove = true;
        } else {
            return false;
        }

        if (player.getEnergy() < energyCost) {
            damageDealt = 0;
            damageRecieved = 0;
            return false;
        }

        player.setEnergy(-energyCost);
        damageDealt = 0;
        damageRecieved = 0;

        if (defensiveMove) {
            shieldActive = true;
        } else {
            int damage = player.getAttack() + movePower - enemy.getDefense();
            if (damage < 1) {
                damage = 1;
            }
            if (enemyGuardActive) {
                damage = damage / 2;
                enemyGuardActive = false;
            }
            if (damage < 1) {
                damage = 1;
            }
            enemy.setHealth(-damage);
            damageDealt = damage;
        }

        if (checkWinner(index)) {
            return true;
        }

        enemyAttack(index);
        return true;
    }

    public void enemyAttack(int index) {
        if (!isFighting || battleOver || index < 0 || index >= enemies.size()) {
            return;
        }

        Enemy enemy = enemies.get(index);

        if (enemy.getHealth() <= 30 && enemy.getInventory().size() > 0) {
            useItemEnemy(0, index);
        }

        int enemyMoveIndex = 0;

        if (enemy.getHealth() <= 40) {
            enemyGuardActive = true;
            enemyMoveIndex = 0;
        } else if (player.getHealth() <= 50) {
            enemyMoveIndex = 1;
        }

        String enemyMove = enemy.getMovesTOUse(enemyMoveIndex);
        int damage = enemy.getAttack();

        if (enemyMove.equals("Fire Blast")) {
            damage += 3;
        } else if (enemyMove.equals("Fire Sword Strike")) {
            damage += 7;
        } else if (enemyMove.equals("Earth Stampede")) {
            damage += 5;
        } else if (enemyMove.equals("Earth Blast")) {
            damage += 2;
        } else if (enemyMove.equals("Ice Pierce")) {
            damage += 4;
        } else if (enemyMove.equals("Water Whip")) {
            damage += 6;
        } else if (enemyMove.equals("Wind Breath")) {
            damage += 2;
        } else if (enemyMove.equals("Wind Blast")) {
            damage += 5;
        }

        if (enemy.getName().equals("Dai Li Agent")) {
            player.setEnergy(-5);
        } else if (enemy.getName().equals("Azula")) {
            damage += 5;
        } else if (enemy.getName().equals("Fire Lord Ozai")) {
            damage += 8;
        } else if (enemy.getName().equals("Zuko")) {
            damage += 1;
        }

        damage -= player.getDefence();

        if (damage < 1) {
            damage = 1;
        }

        if (shieldActive) {
            damage = damage / 2;
            shieldActive = false;
        }

        if (damage < 1) {
            damage = 1;
        }

        player.setHealth(-damage);
        damageRecieved = damage;
        enemyMoveNumber = enemyMoveIndex + 1;
        checkWinner(index);
    }

    public boolean checkWinner(int index) {
        if (index < 0 || index >= enemies.size()) {
            return false;
        }
        if (battleOver) {
            return true;
        }

        Enemy enemy = enemies.get(index);

        if (enemy.getHealth() <= 0) {
            battleOver = true;
            isFighting = false;
            winner = "Aang";
            player.setMoney(enemy.getRewardMoney());
            player.setLevel();
            player.setHealth(10);
            player.setEnergy(20);
            enemiesDefeated++;

            if (lockedEnemies.size() > 0) {
                enemies.add(lockedEnemies.get(0));
                lockedEnemies.remove(0);
            }
        } else if (player.getHealth() <= 0) {
            battleOver = true;
            isFighting = false;
            winner = enemy.getName();
        }

        return battleOver;
    }

    public boolean buyItem(int index) {
        if (index < 0 || index >= store.size()) {
            return false;
        }

        Item item = store.get(index);

        if (player.getMoney() < item.getPrice()) {
            return false;
        }

        player.setMoney(-item.getPrice());
        player.addItem(item);
        return true;
    }

    public boolean useItem(int index) {
        if (index < 0 || index >= player.getInventory().size()) {
            return false;
        }

        Item item = player.getInventory().get(index);
        item.use(player);
        player.removeItem(item);
        return true;
    }

    public boolean useItemEnemy(int index, int enemyIndex) {
        if (enemyIndex < 0 || enemyIndex >= enemies.size()) {
            return false;
        }

        Enemy enemy = enemies.get(enemyIndex);

        if (index < 0 || index >= enemy.getInventory().size()) {
            return false;
        }

        Item item = enemy.getInventory().get(index);
        item.useEnemy(enemy);
        enemy.removeItem(item);
        return true;
    }

    public boolean enemybuyItem(int index, int enemyIndex) {
        if (index < 0 || index >= store.size() || enemyIndex < 0 || enemyIndex >= enemies.size()) {
            return false;
        }

        Enemy enemy = enemies.get(enemyIndex);
        Item item = store.get(index);

        if (enemy.getMoney() < item.getPrice()) {
            return false;
        }

        enemy.setMoney(-item.getPrice());
        enemy.addItem(item);
        return true;
    }
}
