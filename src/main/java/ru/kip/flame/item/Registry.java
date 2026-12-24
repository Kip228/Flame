package ru.kip.flame.item;

import java.util.HashMap;
import java.util.Map;

public class Registry {
    private static final Map<String, Item> registry = new HashMap<>();

    public static void reg(Item item) {
        registry.put(item.getId(), item);
    }

    public static Item get(String id) {
        return registry.get(id);
    }
}
