package ru.kip.flame.util;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class Effect {
    public static void giveEffect(Player player, PotionEffectType potionEffectType, int amplifier, int duration) {

        PotionEffect effect = player.getPotionEffect(potionEffectType);

        if (effect != null && ((effect.getAmplifier() >= amplifier && effect.getDuration() > 2)))
            return;

        player.addPotionEffect(new PotionEffect(
                potionEffectType,
                duration,
                amplifier,
                true,
                false
        ));
    }

    public static void giveEffect(Player player, PotionEffectType potionEffectType, int amplifier) {
        giveEffect(
                player,
                potionEffectType,
                amplifier,
                4
        );
    }
}
