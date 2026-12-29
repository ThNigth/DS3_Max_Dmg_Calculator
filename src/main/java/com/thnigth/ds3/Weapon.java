package com.thnigth.ds3;

public record Weapon(
        String name,
        double baseDamage,
        int requiredStrength,
        int requiredDexterity,
        int requiredIntelligence,
        int requiredFaith,
        double strengthScaling,
        double dexterityScaling,
        double intelligenceScaling,
        double faithScaling) {

    public Weapon {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del arma no puede estar vacio.");
        }
        if (baseDamage < 0) {
            throw new IllegalArgumentException("El daño base no puede ser negativo.");
        }
    }
}
