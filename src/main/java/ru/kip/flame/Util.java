package ru.kip.flame;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class Util {
    public static String getId(ItemStack itemStack) {
        ItemMeta meta = itemStack.getItemMeta();

        if (meta.getPersistentDataContainer().has(Keys.ID, PersistentDataType.STRING)) {
            return meta.getPersistentDataContainer().get(Keys.ID, PersistentDataType.STRING);
        }

        return null;
    }
}
