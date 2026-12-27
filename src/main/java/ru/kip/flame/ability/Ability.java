package ru.kip.flame.ability;

import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import java.util.List;

public abstract class Ability {
    private final Component name;
    private final List<Component> lore;
    private final Long cooldown;

    protected Ability(Component name, List<Component> lore, Long time) {
        this.name = name;
        this.lore = lore;
        this.cooldown = time;
    }

    public abstract void use(Player player);
    public Long getCooldown() {
        return this.cooldown;
    }

    public Component getName() { return this.name; }
    public List<Component> getLore() { return this.lore; }
}
