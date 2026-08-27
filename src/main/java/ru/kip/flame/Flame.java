package ru.kip.flame;

import org.bukkit.plugin.java.JavaPlugin;

public final class Flame extends JavaPlugin{
    private static Flame instance;

    public static Flame getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;
    }

    @Override
    public void onDisable() {}
}