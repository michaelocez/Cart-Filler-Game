package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Health;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test Health implementation
 */

public class HealthTest {
    private Health health;

    /**
     * Sets up a new Health object with an initial health value of 100 before each test.
     */
    @BeforeEach
    public void setUp() {
        health = new Health(10);
    }

    /**
     * Tests the takeDamage(int) method by applying 20 damage.
     * Checks if the health decreases by the correct amount.
     */
    @Test
    public void testTakeDamage() {
        health.takeDamage(2);
        assertEquals(8, health.getCurrentHealth());
    }

    /**
     * Tests the takeDamage(int) method when the damage exceeds the current health.
     * Verifies that the health becomes negative if the damage exceeds the current health.
     */
    @Test
    public void testTakeDamageWhenDamageExceedsCurrentHealth() {
        health.takeDamage(12);
        assertEquals(-2, health.getCurrentHealth());
    }

    /**
     * Tests the getCurrentHealth() method.
     * Verifies that it returns the correct current health value.
     */
    @Test
    public void testGetCurrentHealth() {
        assertEquals(10, health.getCurrentHealth());
    }
}