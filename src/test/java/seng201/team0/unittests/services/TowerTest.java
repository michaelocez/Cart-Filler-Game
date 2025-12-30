package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Tower;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TowerTest {
    private Tower tower;

    /**
     * Sets up a new Tower object with parameters before each test.
     */
    @BeforeEach
    public void setUp() {
        tower = new Tower("Wizard", "100", "2", "3");
    }

    /**
     * Tests the getName() method.
     * Verifies if the name of the tower is returned correctly.
     */
    @Test
    public void testGetName() {
        assertEquals("Wizard", tower.getName());
    }

    /**
     * Tests the getCost() method.
     * Verifies if the cost of the tower is returned correctly.
     */
    @Test
    public void testGetCost() {
        assertEquals("100", tower.getCost());
    }

    /**
     * Tests the #getResourceAmount() method.
     * Verifies if the resource amount of the tower is returned correctly.
     */
    @Test
    public void testGetResourceAmount() {
        assertEquals("2", tower.getResourceAmount());
    }

    /**
     * Tests the increaseResourceAmount() method.
     * Verifies if the resource amount of the tower increases correctly.
     */
    @Test
    public void testIncreaseResourceAmount() {
        tower.increaseResourceAmount();
        assertEquals("3", tower.getResourceAmount());
    }

    /**
     * Tests the decreaseResourceAmount() method.
     * Verifies if the resource amount of the tower decreases correctly.
     */
    @Test
    public void testDecreaseResourceAmount() {
        tower.decreaseResourceAmount();
        assertEquals("1", tower.getResourceAmount());
    }

    /**
     * Tests the getSecondsPerAttack() method.
     * Verifies if the seconds per attack of the tower is returned correctly.
     */
    @Test
    public void testSecondsPerAttack() {
        assertEquals("3", tower.getSecondsPerAttack());
    }

    /**
     * Tests the decreaseSecondsPerAttack() method.
     * Verifies if the seconds per attack of the tower decreases correctly.
     */
    @Test
    public void testDecreaseSecondsPerAttack() {
        tower.decreaseSecondsPerAttack();
        assertEquals("2", tower.getSecondsPerAttack());
    }

    /**
     * Tests the increaseSecondsPerAttack() method.
     * Verifies if the seconds per attack of the tower increases correctly.
     */
    @Test
    public void testIncreaseSecondsPerAttack() {
        tower.increaseSecondsPerAttack();
        assertEquals("4", tower.getSecondsPerAttack());
    }
}
