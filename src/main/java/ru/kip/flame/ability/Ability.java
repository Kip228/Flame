package ru.kip.flame.ability;

import org.bukkit.entity.Player;

public abstract class Ability {
    public abstract void use(Player player);
    public abstract Long time();
}
