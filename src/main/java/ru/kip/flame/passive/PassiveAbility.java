package ru.kip.flame.passive;

import net.kyori.adventure.text.Component;

import java.util.EnumMap;
import java.util.List;

public abstract class PassiveAbility {
    private final Component name;
    private final List<Component> lore;
    private final PassiveMode mode;

    protected PassiveAbility(Component name, List<Component> lore, PassiveMode mode) {
        this.name = name;
        this.lore = List.copyOf(lore);
        this.mode = mode;
    }

    public Component getName() { return this.name; }
    public List<Component> getLore() { return this.lore; }

    public PassiveMode getMode() { return this.mode; }

    public EnumMap<Stat, Integer> getStats() {
        return new EnumMap<>(Stat.class);
    }
}
