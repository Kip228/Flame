package ru.kip.flame.item;

import ru.kip.flame.components.CraftComponent;
import java.util.HashMap;
import java.util.Map;
import static org.bukkit.Bukkit.getServer;

public class Registry {
    private static final Map<String, Item> registry = new HashMap<>();

    public static void reg(Item item) {
        registry.put(item.getId(), item);
        if (item instanceof CraftComponent component) {
            getServer().addRecipe(component.createRecipe());
        }
    }

    public static Item get(String id) {
        return registry.get(id);
    }
}
