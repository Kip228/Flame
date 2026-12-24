package ru.kip.flame.passive;

import org.bukkit.potion.PotionEffectType;

public enum Stat {
    FIRE_RESISTANCE(PotionEffectType.FIRE_RESISTANCE),
    REGENERATION(PotionEffectType.REGENERATION);

    private final PotionEffectType potionEffect;
    Stat(PotionEffectType potionEffectType) {
        this.potionEffect = potionEffectType;
    }

    public PotionEffectType getPotionEffect() {
        return potionEffect;
    }
}
