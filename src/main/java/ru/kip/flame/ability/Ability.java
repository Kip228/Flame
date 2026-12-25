package ru.kip.flame.ability;

import org.bukkit.entity.Player;

public abstract class Ability {
    private final Long cooldown;

    protected Ability(Long time) {
        this.cooldown = time;
    }

    public abstract void use(Player player);
    public Long getCooldown() {
        return this.cooldown;
    }
}
