package ru.kip.flame;

import java.util.EnumMap;

public abstract class PassiveAbility {
    public abstract PassiveMode getMode();

    public EnumMap<Stat, Integer> getStats() {
        return new EnumMap<>(Stat.class);
    }
}
