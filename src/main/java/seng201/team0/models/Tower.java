package seng201.team0.models;

import java.time.Duration;
import java.time.Instant;
import java.util.Random;

/**
 * Represents a tower in the game.
 */
public class Tower {
    private static final String[] COST = {"100", "150", "200"};
    private static final String[] SPA = {"1", "2", "3", "4"};
    private static final String[] RA = {"2", "4", "6", "8"};
    private String name;
    private final String cost;
    private String resourceAmount;
    private String secondsPerAttack;
    private Instant lastAttackTime;
    private Duration cooldown;

    /**
     * Constructs a tower with specified attributes.
     *
     * @param name The name of the tower.
     * @param cost The cost of the tower.
     * @param resourceAmount The resource amount per fill of the tower.
     * @param secondsPerAttack The time interval between attack.
     */
    public Tower(String name, String cost, String resourceAmount, String secondsPerAttack) {
        this.name = name;
        this.cost = cost;
        this.resourceAmount = resourceAmount;
        this.secondsPerAttack = secondsPerAttack;
    }

    /**
     * Constructs a tower with random attributes based on predefined arrays.
     *
     * @param name The name of the tower.
     */
    public Tower(String name) {
        Random random = new Random();
        this.name = name;
        this.cost = COST[random.nextInt(COST.length)];
        this.resourceAmount = RA[random.nextInt(RA.length)];
        this.secondsPerAttack = SPA[random.nextInt(SPA.length)];
        this.cooldown = Duration.ofSeconds(Integer.parseInt(secondsPerAttack));
    }

    /**
     * Retrieves the name of the tower.
     *
     * @return The name of the tower.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the cost of the tower.
     *
     * @return The cost of the tower.
     */
    public String getCost() {
        return cost;
    }

    /**
     * Retrieves the resource amount of the tower.
     *
     * @return The resource amount of the tower.
     */
    public String getResourceAmount() {
        return resourceAmount;
    }

    /**
     * Increases the resource amount per fill of the tower.
     */
    public void increaseResourceAmount(){
        int newDamage = Integer.parseInt(resourceAmount) + 1;
        resourceAmount = String.valueOf(newDamage);
    }

    /**
     * Decreases the seconds per attack of the tower.
     */
    public void decreaseSecondsPerAttack(){
        int newSecondsPerAttack = Integer.parseInt(secondsPerAttack) - 1;
        if (newSecondsPerAttack < 1){
            newSecondsPerAttack = 1;
        }
        secondsPerAttack = String.valueOf(newSecondsPerAttack);
    }

    /**
     * Decreases the resource amount per fill of the tower.
     */
    public void decreaseResourceAmount(){
        if (Integer.parseInt(resourceAmount) > 1) {
            int newDamage = Integer.parseInt(resourceAmount) - 1;
            resourceAmount = String.valueOf(newDamage);
        }
    }

    /**
     * Increases the seconds per attack of the tower.
     */
    public void increaseSecondsPerAttack(){
        int newSecondsPerAttack = Integer.parseInt(secondsPerAttack) + 1;
        secondsPerAttack = String.valueOf(newSecondsPerAttack);
    }

    /**
     * Retrieves the seconds per attack of the tower.
     *
     * @return The seconds per attack of the tower.
     */
    public String getSecondsPerAttack() {
        return secondsPerAttack;
    }

    /**
     * Applies upgrades to the tower, modifying its attributes.
     */
    public void applyUpgrades(){
        decreaseSecondsPerAttack();
        decreaseSecondsPerAttack();
        increaseResourceAmount();
        increaseResourceAmount();
        increaseResourceAmount();
        increaseResourceAmount();
        increaseResourceAmount();
        this.name = name + " Upgrade";
    }

    /**
     * Checks if the tower is ready to attack based on its cooldown.
     *
     * @return True if the tower is ready to attack, false otherwise.
     */
    public boolean canAttack() {
        if (lastAttackTime == null) {
            return true; // Tower hasn't attacked yet
        }
        Instant currentTime = Instant.now();
        Duration timeSinceLastAttack = Duration.between(lastAttackTime, currentTime);
        return timeSinceLastAttack.compareTo(cooldown) >= 0;
    }

    /**
     * Records the time of the tower's attack.
     */
    public void attack() {
        lastAttackTime = Instant.now();
    }

    /**
     * Retrieves the damage to the tower.
     *
     * @return The damage to the tower.
     */
    public int getDamage(){
        return Integer.parseInt(resourceAmount);
    }


}
