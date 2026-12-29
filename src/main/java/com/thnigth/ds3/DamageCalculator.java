package com.thnigth.ds3;

import java.util.List;
import java.util.Objects;

public final class DamageCalculator {
    public Result calculateBest(List<Weapon> weapons, List<Buff> buffs, CharacterStats stats) {
        Objects.requireNonNull(weapons, "weapons");
        Objects.requireNonNull(buffs, "buffs");
        Objects.requireNonNull(stats, "stats");

        Result best = null;
        for (Weapon weapon : weapons) {
            for (Buff buff : buffs) {
                int effectiveStrength =
                        stats.strength() + buff.strengthBonus();
                int effectiveDexterity =
                        stats.dexterity() + buff.dexterityBonus();
                int effectiveIntelligence =
                        stats.intelligence() + buff.intelligenceBonus();
                int effectiveFaith =
                        stats.faith() + buff.faithBonus();

                if (!meetsRequirements(
                        weapon,
                        effectiveStrength,
                        effectiveDexterity,
                        effectiveIntelligence,
                        effectiveFaith)) {
                    continue;
                }

                double estimatedDamage = estimateDamage(
                        weapon,
                        effectiveStrength,
                        effectiveDexterity,
                        effectiveIntelligence,
                        effectiveFaith) * buff.multiplier();
                if (best == null || estimatedDamage > best.estimatedDamage()) {
                    best = new Result(weapon, buff, estimatedDamage);
                }
            }
        }

        if (best == null) {
            throw new IllegalArgumentException("No hay combinaciones de arma y buff validas.");
        }
        return best;
    }

    private boolean meetsRequirements(
            Weapon weapon,
            int strength,
            int dexterity,
            int intelligence,
            int faith) {
        return strength >= weapon.requiredStrength()
                && dexterity >= weapon.requiredDexterity()
                && intelligence >= weapon.requiredIntelligence()
                && faith >= weapon.requiredFaith();
    }

    private double estimateDamage(
            Weapon weapon,
            int strength,
            int dexterity,
            int intelligence,
            int faith) {
        return weapon.baseDamage()
                + strength * weapon.strengthScaling()
                + dexterity * weapon.dexterityScaling()
                + intelligence * weapon.intelligenceScaling()
                + faith * weapon.faithScaling();
    }

    public record Result(Weapon weapon, Buff buff, double estimatedDamage) {
    }
}
