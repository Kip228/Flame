package ru.kip.flame.ability;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public abstract class AttackAbility {
    private final Long cooldown;

    protected AttackAbility(Long time) {
        this.cooldown = time;
    }

    public abstract void use(Player player, Entity target);
    public Long getCooldown() {
        return this.cooldown;
    }
}
