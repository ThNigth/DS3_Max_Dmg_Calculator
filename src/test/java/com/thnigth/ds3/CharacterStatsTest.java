package com.thnigth.ds3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class CharacterStatsTest {
    @Test
    void rejectsValuesOutsideAllowedRange() {
        assertThrows(IllegalArgumentException.class,
                () -> new CharacterStats(0, 40, 40, 40));
        assertThrows(IllegalArgumentException.class,
                () -> new CharacterStats(40, 100, 40, 40));
    }
}
