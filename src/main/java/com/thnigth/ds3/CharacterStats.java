package com.thnigth.ds3;

public record CharacterStats(int strength, int dexterity, int intelligence, int faith) {
    public CharacterStats {
        validate("Fuerza", strength);
        validate("Destreza", dexterity);
        validate("Inteligencia", intelligence);
        validate("Fe", faith);
    }

    private static void validate(String name, int value) {
        if (value < 1 || value > 99) {
            throw new IllegalArgumentException(name + " debe estar entre 1 y 99.");
        }
    }
}
