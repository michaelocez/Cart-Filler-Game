package seng201.team0;

import javafx.scene.control.Button;
import seng201.team0.models.Tower;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * The GameEnvironment class represents the environment of the game, including the player's progress,
 * available towers, score, and cash.
 */
public class GameEnvironment {
    private String name;
    private int numRounds;
    private final List<Tower> defaultTowers = new ArrayList<>();
    private  final List<Tower> upgradeTowers = new ArrayList<>();
    private List<Tower> towerList;
    private int score;
    private int cash;
    private Random random = new Random();

    /**
     * Constructs a new GameEnvironment object and initializes the default and upgrade towers.
     */
    public GameEnvironment() {
        defaultTowers.addAll(List.of(new Tower("Wizard"), new Tower("Santa"),
                new Tower("Mort Goldman"), new Tower("Lumberjack")));

        Tower wizardUpgrade = new Tower("Wizard Upgrade", "250", "+5", "-2");
        Tower santaUpgrade = new Tower("Santa Upgrade", "250", "+5", "-2");
        Tower mortUpgrade = new Tower("Mort Goldman Upgrade", "250", "+5", "-2");
        Tower lumberjackUpgrade = new Tower("Lumberjack Upgrade", "250", "+5", "-2");

        upgradeTowers.addAll(List.of(wizardUpgrade, santaUpgrade, mortUpgrade, lumberjackUpgrade));
    }

    /**
     * Gets the list of default towers.
     *
     * @return The list of default towers.
     */
    public List<Tower> getDefaultTowers() {
        return defaultTowers;
    }

    /**
     * Gets the list of upgrade towers.
     *
     * @return The list of upgrade towers.
     */
    public List<Tower> getUpgradeTowers() {
        return upgradeTowers;
    }

    /**
     * Returns the singleton instance of the GameEnvironment class.
     *
     * @return The singleton instance of GameEnvironment.
     */
    private static class Holder {
        private static final GameEnvironment INSTANCE = new GameEnvironment();
    }

    public static GameEnvironment getInstance() {
        return Holder.INSTANCE;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumRounds() {
        return numRounds;
    }

    public void setNumRounds(int numRounds) {
        this.numRounds = numRounds;
    }

    public void setTowerList(List<Tower> towerList) {
        this.towerList = towerList;
    }

    public List<Tower> getTowerList() {
        return towerList;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore(int points) {
        this.score += points;
    }

    public void resetScore() {
        this.score = 0;
    }

    public int getCash() {
        return cash;
    }

    public void updateCash(int value) {
        this.cash += value;
    }

    public void resetCash() {
        this.cash = 0;
    }


    /**
     * Handles random events in the game, such as buffing or debuffing towers.
     *
     * @param placedTowers The list of buttons representing placed towers.
     * @param buttonTowerMap A map linking tower buttons to tower objects.
     * @return A message indicating the result of the random event.
     */
    public String handleRandomEvents(List<Button> placedTowers, Map<Button, Tower> buttonTowerMap) {
        // 1/5 chance to trigger an event
        int randomNumber = random.nextInt(5);
        System.out.println(randomNumber);
        if (randomNumber == 0) {
            int randomNumberStat = random.nextInt(2);
            if (randomNumberStat == 0) {
                for (Button towerButton : placedTowers) {
                    Tower tower = buttonTowerMap.get(towerButton);
                    tower.increaseResourceAmount();
                    tower.decreaseSecondsPerAttack();
                    return "Tower Buffed";
                }
            } else {
                for (Button towerButton : placedTowers) {
                    Tower tower = buttonTowerMap.get(towerButton);
                    tower.decreaseResourceAmount();
                    tower.increaseSecondsPerAttack();
                    return "Tower Debuffed";
                }
            }
            return " ";
        }

        return "";
    }
}
