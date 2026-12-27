package ru.kip.flame.ability;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.List;

public abstract class AttackAbility {
    private final Component name;
    private final List<Component> lore;
    private final Long cooldown;

    protected AttackAbility(Component name, List<Component> lore, Long time) {
        this.name = name;
        this.lore = lore;
        this.cooldown = time;
    }

    public abstract void use(Player player, Entity target);
    public Long getCooldown() {
        return this.cooldown;
    }

    public Component getName() { return this.name; }
    public List<Component> getLore() { return this.lore; }
}
