package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Cart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CartTest {
    private Cart cart;

    /**
     * Sets up a new Cart object with parameters before each test.
     */
    @BeforeEach
    public void setUp() {
        cart = new Cart(5, 15, "Coal");
    }

    /**
     * Tests the canBeAttacked(String) method.
     * Checks if the cart can be attacked by certain types of towers.
     */
    @Test
    public void testCanBeAttacked() {
        assertTrue(cart.canBeAttacked("Santa"));
        assertFalse(cart.canBeAttacked("Wizard"));
    }

    /**
     * Tests the increaseMaxHealth(int) method.
     * Verifies if the maximum health of the cart increases by the specified amount.
     */
    @Test
    public void testIncreaseMaxHealth() {
        cart.increaseMaxHealth(5);
        assertEquals(10, cart.getResourceNeeded());
    }

    /**
     * Tests the getResourceNeeded() method.
     * Verifies if the resource needed to attack is returned correctly.
     */
    @Test
    public void testGetResourceNeeded() {
        assertEquals(5, cart.getResourceNeeded());
    }

    /**
     * Tests the getSecondsOnScreen() method.
     * Verifies if the seconds on screen for the cart is returned correctly.
     */
    @Test
    public void testGetSecondsOnScreen() {
        assertEquals(15, cart.getSecondsOnScreen());
    }

    /**
     * Tests the getResourceType() method.
     * Verifies if the resource type of the cart is returned correctly.
     */
    @Test
    public void testGetResourceType() {
        assertEquals("Coal", cart.getResourceType());
    }
}
