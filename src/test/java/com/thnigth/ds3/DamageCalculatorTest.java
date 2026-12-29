package com.thnigth.ds3;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DamageCalculatorTest {
    @Test
    void appliesStatBonusesAndReturnsBestCombination() {
        Weapon sword = new Weapon("Sword", 100, 12, 0, 0, 0, 1, 0, 0, 0);
        Weapon greatsword = new Weapon("Greatsword", 150, 16, 0, 0, 0, 0.5, 0, 0, 0);
        Buff ring = new Buff("Knight", 1.0, 5, 0, 0, 0);
        Buff none = new Buff("None", 1.0, 0, 0, 0, 0);

        DamageCalculator.Result result = new DamageCalculator().calculateBest(
                List.of(sword, greatsword),
                List.of(ring, none),
                new CharacterStats(10, 10, 10, 10));

        assertEquals("Sword", result.weapon().name());
        assertEquals("Knight", result.buff().name());
        assertEquals(115.0, result.estimatedDamage());
    }

    @Test
    void usesMultiplierWhenComparingWeapons() {
        Weapon sword = new Weapon("Sword", 100, 10, 0, 0, 0, 0, 0, 0, 0);
        Buff boosted = new Buff("Boosted", 1.2, 0, 0, 0, 0);
        Buff none = new Buff("None", 1.0, 0, 0, 0, 0);

        DamageCalculator.Result result = new DamageCalculator().calculateBest(
                List.of(sword),
                List.of(none, boosted),
                new CharacterStats(10, 10, 10, 10));

        assertEquals("Boosted", result.buff().name());
        assertEquals(120.0, result.estimatedDamage());
    }
}
