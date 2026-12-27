package ru.kip.flame.ability;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import java.util.List;

public abstract class AttackAbility {
    private final Component name;
    private final List<Component> lore;
    private final long cooldown;

    protected AttackAbility(Component name, List<Component> lore, long time) {
        this.name = name;
        this.lore = List.copyOf(lore);
        this.cooldown = time;
    }

    public abstract void use(Player player, Entity target);
    public Long getCooldown() {
        return this.cooldown;
    }

    public Component getName() { return this.name; }
    public List<Component> getLore() { return this.lore; }
}
