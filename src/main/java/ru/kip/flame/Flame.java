package ru.kip.flame;

import org.bukkit.plugin.java.JavaPlugin;
import ru.kip.flame.item.Registry;
import ru.kip.flame.items.FireBookFirst;
import ru.kip.flame.items.FireBookFourth;
import ru.kip.flame.items.FireBookSecond;
import ru.kip.flame.items.FireBookThird;
import ru.kip.flame.listeners.*;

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
        getServer().getPluginManager().registerEvents(new RecipeCheckerUUID(), this);

        Registry.reg(new FireBookFirst());
        Registry.reg(new FireBookSecond());
        Registry.reg(new FireBookThird());
        Registry.reg(new FireBookFourth());

        PassiveHolder.runPassive();
    }

    @Override
    public void onDisable() {}
}