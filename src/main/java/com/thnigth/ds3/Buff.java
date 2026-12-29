package com.thnigth.ds3;

public record Buff(
        String name,
        double multiplier,
        int strengthBonus,
        int dexterityBonus,
        int intelligenceBonus,
        int faithBonus) {

    public Buff {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del buff no puede estar vacio.");
        }
        if (multiplier <= 0) {
            throw new IllegalArgumentException("El multiplicador debe ser positivo.");
        }
    }
}
