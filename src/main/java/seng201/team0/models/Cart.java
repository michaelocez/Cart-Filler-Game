package seng201.team0.models;

import java.util.Objects;
import java.util.Random;

/**
 * The Cart class represents a cart in the game, which carries resources and requires certain towers to be defended against.
 */
public class Cart {
    private static final int[] HP = {5, 15};
    private static final int[] SECONDS_ON_SCREEN = {15, 7};
    private static final String[] RESOURCE_TYPE = {"All", "Coal", "Fire", "Gold", "Wood"};
    private int resourceNeeded;
    private final int secondsOnScreen;
    private final String resourceType;

    /**
     * Maps the resource type of the cart to the corresponding tower type that can attack it.
     *
     * @param cartType The type of resource carried by the cart.
     * @return The corresponding tower type that can attack the cart.
     */
    private String compareTypes(String cartType) {
        return switch (cartType) {
            case "Coal" -> "Santa";
            case "Fire" -> "Wizard";
            case "Gold" -> "Mort Goldman";
            case "Wood" -> "Lumberjack";
            default -> "";
        };
    }

    /**
     * Constructs a Cart object with specified resource needed, seconds on screen, and resource type.
     *
     * @param resourceNeeded The amount of resource needed by the cart.
     * @param secondsOnScreen The duration the cart remains on screen.
     * @param resourceType The type of resource carried by the cart.
     */
    public Cart(int resourceNeeded, int secondsOnScreen, String resourceType) {
        this.resourceNeeded = resourceNeeded;
        this.secondsOnScreen = secondsOnScreen;
        this.resourceType = resourceType;
    }

    /**
     * Constructs a Cart object for a specific game mode with random attributes.
     *
     * @param gameMode The game mode for which the cart is being created.
     */
    public Cart(String gameMode) {
        Random random = new Random();
        if(Objects.equals(gameMode, "Easy")){
            this.resourceNeeded = HP[0];
            this.secondsOnScreen = SECONDS_ON_SCREEN[0];
        }
        else{
            this.resourceNeeded = HP[1];
            this.secondsOnScreen = SECONDS_ON_SCREEN[1];
        }
        this.resourceType = RESOURCE_TYPE[random.nextInt(RESOURCE_TYPE.length)];
    }

    /**
     * Gets the resource needed by the cart.
     *
     * @return The amount of resource needed.
     */
    public int getResourceNeeded() {
        return resourceNeeded;
    }

    /**
     * Gets the duration the cart remains on screen.
     *
     * @return The duration in seconds.
     */
    public int getSecondsOnScreen() {
        return secondsOnScreen;
    }

    /**
     * Gets the type of resource carried by the cart.
     *
     * @return The resource type.
     */
    public String getResourceType() {
        return resourceType;
    }

    /**
     * Increases the maximum health of the cart.
     *
     * @param increasedBy The amount by which the health is increased.
     */
    public void increaseMaxHealth(int increasedBy){
        resourceNeeded += increasedBy;
    }

    /**
     * Checks if the cart can be attacked by a specific tower type.
     *
     * @param towerType The type of tower.
     * @return True if the cart can be attacked by the tower, false otherwise.
     */
    public boolean canBeAttacked(String towerType){
        if (Objects.equals(resourceType, "All")){
            return true;
        } else return Objects.equals(compareTypes(resourceType), towerType) || (compareTypes(resourceType) + " Upgrade").equals(towerType);
    }
}
