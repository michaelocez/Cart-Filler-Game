package seng201.team0.models;


/**
 * Represents the health of the cart.
 */
public class Health {
    private int value;

    /**
     * Constructs a Health object with the specified initial health value.
     *
     * @param value The initial health value.
     */
    public Health(int value) {
        this.value = value;
    }

    /**
     * Reduces the health by the specified amount of damage.
     *
     * @param damage The amount of damage taken.
     */
    public void takeDamage(int damage) {
        this.value = value - damage;
    }

    /**
     * Get the current health value.
     *
     * @return The current health value.
     */
    public int getCurrentHealth() {
        return value;
    }
}
