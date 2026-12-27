
package com.example.atla;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.input.MouseEvent;

public class HelloController {

    public ListView listViewMoves;
    public ListView listViewEnemies;
    public Label labelDialogue;
    public String move;
    public ListView listViewInventory;
    public ListView listViewStore;
    public Tab tab1;
    public Tab tab2;
    public Label labelStats;
    public Label mainDialogue;
    @FXML
    private Label welcomeText;
    private Manager manager = new Manager();

    private int whatMovesClicked = -1;
    private int whatEnemiesClicked = -1;
    private int whatItemClicked = -1;
    private int whatStoreItemClicked = -1;

    @FXML
    protected void onHelloButtonClick() {
        updateListViews();
    }

    public void testMoves() {
        System.out.println(manager.getPlayer().getInventory());
    }

    public void movesClick(MouseEvent mouseEvent) {
        whatMovesClicked = listViewMoves.getSelectionModel().getSelectedIndex();
    }

    public void enemiesClick(MouseEvent mouseEvent) {
        whatEnemiesClicked = listViewEnemies.getSelectionModel().getSelectedIndex();
    }

    public void inventoryClick(MouseEvent mouseEvent) {
        whatItemClicked = listViewInventory.getSelectionModel().getSelectedIndex();
    }

    public void storeClick(MouseEvent mouseEvent) {
        whatStoreItemClicked = listViewStore.getSelectionModel().getSelectedIndex();
    }

    public void buttonBattle(ActionEvent actionEvent) {
        if (manager.getisFighting()) {
            labelDialogue.setText("The battle is already in progress!");
            return;
        }
        if (whatEnemiesClicked == -1) {
            labelDialogue.setText("Select an opponent first!");
            return;
        }
        if (whatEnemiesClicked < 0 || whatEnemiesClicked >= manager.getEnemies().size()) {
            labelDialogue.setText("That opponent is unavailable!");
            return;
        }if (whatEnemiesClicked != manager.getNextEnemyIndex()) {
            labelDialogue.setText("Defeat the current opponent first!");
            return;
        }

        if (!manager.startBattle(whatEnemiesClicked)) {
            if (manager.getPlayer().getHealth() <= 0) {
                labelDialogue.setText("Aang needs to recover before fighting again!");
            } else {
                labelDialogue.setText("You cannot start this battle yet!");
            }
            return;
        }

        if (manager.getCurrentEnemy(whatEnemiesClicked).getBending().equals("Fire")) {
            labelDialogue.setText("Aang: I won't let the Fire Nation destroy the world!");
        } else if (manager.getCurrentEnemy(whatEnemiesClicked).getBending().equals("Earth")) {
            labelDialogue.setText("Aang: I need to stay focused. This opponent is strong!");
        } else if (manager.getCurrentEnemy(whatEnemiesClicked).getBending().equals("Water")) {
            labelDialogue.setText("Aang: Let's see what you've got!");
        } else {
            labelDialogue.setText("Aang: I'm ready for this battle!");
        }

        updateListViews();
    }

    public void useMove(ActionEvent actionEvent) {
        if (!manager.getisFighting()) {
            labelDialogue.setText("Start a battle first!");
            return;
        }

        if (whatMovesClicked < 0 || whatMovesClicked >= manager.getPlayer().getAllMoves().size()) {
            labelDialogue.setText("Select a valid move first!");
            return;
        }

        if (whatEnemiesClicked != manager.getCurrentEnemyIndex()) {
            labelDialogue.setText("Select the opponent you are currently fighting!");
            return;
        }

        move = manager.getPlayer().getMoves(whatMovesClicked);

        boolean successfulMove = manager.useMove(move, whatEnemiesClicked);

        if (!successfulMove) {
            labelDialogue.setText("Not enough energy or this move is unavailable!");
            return;
        }

        if (manager.getisFighting()) {
            if (manager.getDamageDealt() > 0) {
                labelDialogue.setText("Aang uses " + move + "! Damage dealt: " + manager.getDamageDealt() + "\nEnemy counterattack: " + manager.getDamageRecieved());
            } else {
                labelDialogue.setText("Aang uses " + move + "!\nHis shield reduces the enemy's next attack by half.\nEnemy counterattack: " + manager.getDamageRecieved());
            }
        } else if ("Aang".equalsIgnoreCase(manager.getWinner())) {
            labelDialogue.setText("VICTORY! Aang has defeated " + manager.getCurrentEnemy(whatEnemiesClicked).getName() + "! Coins earned: " + manager.getCurrentEnemy(whatEnemiesClicked).getRewardMoney() + "\nThe next opponent has been unlocked!");
        } else if (manager.getWinner() != null) {
            labelDialogue.setText("The battle is over. " + manager.getWinner() + " wins! Recover before trying again.");
        } else {
            labelDialogue.setText("The battle has ended!");
        }

        updateListViews();
    }

    public void updateListViews() {
        listViewMoves.getItems().clear();
        listViewEnemies.getItems().clear();
        listViewInventory.getItems().clear();
        listViewStore.getItems().clear();

        for (int index = 0; index < manager.getPlayer().getAllMoves().size(); index++) {
            listViewMoves.getItems().add(manager.getPlayer().getAllMoves().get(index));
        }

        for (int index = 0; index < manager.getEnemies().size(); index++) {
            listViewEnemies.getItems().add(manager.getEnemies().get(index).getName());
        }

        for (int index = 0; index < manager.getPlayer().getInventory().size(); index++) {
            listViewInventory.getItems().add(manager.getPlayer().getInventory().get(index).getName());
        }

        for (int index = 0; index < manager.getStore().size(); index++) {
            listViewStore.getItems().add(manager.getStore().get(index).getName());
        }

        if (manager.getisFighting() && manager.getCurrentEnemy( manager.getCurrentEnemyIndex()) != null) {
            labelStats.setText("AANG\nHealth: " + manager.getPlayer().getHealth() + "   Energy: " + manager.getPlayer().getEnergy() + "\nAttack: " + manager.getPlayer().getAttack() + "   Defense: " + manager.getPlayer().getDefence() + "\n\nENEMY: " + manager.getCurrentEnemy(manager.getCurrentEnemyIndex()).getName() + "\nHealth: " + manager.getCurrentEnemy(manager.getCurrentEnemyIndex()).getHealth() + "\nDamage dealt: " + manager.getDamageDealt() + "   Damage received: " + manager.getDamageRecieved() + "\nCoins: " + manager.getPlayer().getMoney());
            tab2.setDisable(true);
        } else if (manager.getWinner() != null) {
            labelStats.setText("BATTLE COMPLETE\nWinner: " + manager.getWinner() + "\nAang Health: " + manager.getPlayer().getHealth() + "\nEnergy: " + manager.getPlayer().getEnergy() + "\nLevel: " + manager.getPlayer().getLevel() + "\nCoins: " + manager.getPlayer().getMoney() + "\nEnemies defeated: " + manager.getEnemiesDefeated());
            tab2.setDisable(false);
        } else {
            labelStats.setText("AANG'S JOURNEY\nLevel: " + manager.getPlayer().getLevel() + "\nHealth: " + manager.getPlayer().getHealth() + "\nEnergy: " + manager.getPlayer().getEnergy() + "\nCoins: " + manager.getPlayer().getMoney() + "\n\nChoose your next opponent!");
            tab2.setDisable(false);
        }
    }

    public void buttonStart(ActionEvent actionEvent) {
        updateListViews();
        labelDialogue.setText("Your journey begins! Read the Dialogue tab to continue.");
        mainDialogue.setText("NARRATOR:\n\nWater. Earth. Fire. Air.\n\nLong ago, the four nations lived together in harmony. Each nation was connected to one of the four elements.\n\nBut everything changed when the Fire Nation attacked.\n\nThe Avatar, master of all four elements, was the world's only hope. Yet just when the world needed him most, he disappeared.\n\nOne hundred years passed. The war continued, and hope began to fade.\n\n----------------------------------\n\nSOKKA:\n\nKatara! Are you almost done? We've been out here forever!\n\nKATARA:\n\nJust be patient, Sokka! I'm trying to waterbend!\n\nSOKKA:\n\nWell, whatever you're doing, I hope it catches us some food.\n\nKATARA:\n\nWait... What's that?\n\nNARRATOR:\n\nSomething unexpected was about to change the fate of the entire world.");
    }

    public void buttonBuy(ActionEvent actionEvent) {
        if (manager.getisFighting()) {
            labelDialogue.setText("You cannot shop while fighting!");
            return;
        }

        if (whatStoreItemClicked == -1) {
            labelDialogue.setText("Select an item to buy!");
            return;
        }

        boolean bought = manager.buyItem(whatStoreItemClicked);

        if (bought) {
            labelDialogue.setText("Purchase successful!");
        } else {
            labelDialogue.setText("You do not have enough coins or selected an invalid item.");
        }

        updateListViews();
    }

    public void buttonUseItem(ActionEvent actionEvent) {
        if (whatItemClicked == -1) {
            labelDialogue.setText("Select an item from your inventory!");
            return;
        }

        boolean used = manager.useItem(whatItemClicked);

        if (used) {
            labelDialogue.setText("Item used successfully!");
        } else {
            labelDialogue.setText("You cannot use that item!");
        }

        updateListViews();
    }
}
