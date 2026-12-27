package ru.kip.flame.ability;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import ru.kip.flame.passive.PassiveMode;

import java.util.List;

public abstract class TotemAbility {
    private final Component name;
    private final List<Component> lore;

    protected TotemAbility(Component name, List<Component> lore) {
        this.name = name;
        this.lore = lore;
    }

    public Component getName() { return this.name; }
    public List<Component> getLore() { return this.lore; }

    public abstract void use(Player player);
}
