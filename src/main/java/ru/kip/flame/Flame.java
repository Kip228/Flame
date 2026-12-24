package ru.kip.flame;

import org.bukkit.plugin.java.JavaPlugin;
import ru.kip.flame.listeners.ItemInteractListener;

public final class Flame extends JavaPlugin{
    private static Flame instance;

    public static Flame getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;

        getServer().getPluginManager().registerEvents(new ItemInteractListener(), this);
    }

    @Override
    public void onDisable() {}
}