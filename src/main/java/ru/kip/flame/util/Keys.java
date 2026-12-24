package ru.kip.flame.util;

import org.bukkit.NamespacedKey;
import ru.kip.flame.Flame;

public final class Keys {

    public static final NamespacedKey ID = new NamespacedKey(Flame.getInstance(), "id");
    public static final NamespacedKey UNIQUE_ID = new NamespacedKey(Flame.getInstance(), "uuid");

    private Keys() {}
}
