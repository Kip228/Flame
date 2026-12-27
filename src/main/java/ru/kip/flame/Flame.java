package ru.kip.flame;

import org.bukkit.plugin.java.JavaPlugin;
import ru.kip.flame.item.Registry;
import ru.kip.flame.items.FireBookFirst;
import ru.kip.flame.listeners.ItemInstructionListener;
import ru.kip.flame.listeners.ItemInteractListener;
import ru.kip.flame.listeners.PassiveHolder;
import ru.kip.flame.listeners.TotemEventListener;

public final class Flame extends JavaPlugin{
    private static Flame instance;

    public static Flame getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;

        getServer().getPluginManager().registerEvents(new ItemInteractListener(), this);
        getServer().getPluginManager().registerEvents(new TotemEventListener(), this);
        getServer().getPluginManager().registerEvents(new ItemInstructionListener(), this);

        Registry.reg(new FireBookFirst());

        PassiveHolder.runPassive();
    }

    @Override
    public void onDisable() {}
}