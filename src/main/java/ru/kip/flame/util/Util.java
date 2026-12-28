package ru.kip.flame.util;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.UUID;

public class Util {
    public static String getId(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir())
            return null;

        ItemMeta meta = itemStack.getItemMeta();

        if (meta == null)
            return null;

        return meta.getPersistentDataContainer().get(
                Keys.ID,
                PersistentDataType.STRING
        );
    }

    public static UUID getUUID(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir())
            return null;

        ItemMeta meta = itemStack.getItemMeta();

        if (meta == null)
            return null;

        String uuid = meta.getPersistentDataContainer().get(
                Keys.UNIQUE_ID,
                PersistentDataType.STRING
        );

        if (uuid == null)
            return null;

        try {
            return UUID.fromString(uuid);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }

    public static void giveUUID(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir())
            return;

        ItemMeta meta = itemStack.getItemMeta();

        if (meta == null)
            return;

        if (meta.getPersistentDataContainer()
                .has(Keys.UNIQUE_ID, PersistentDataType.STRING))
            return;

        UUID uuid = UUID.randomUUID();
        meta.getPersistentDataContainer().set(
                        Keys.UNIQUE_ID,
                        PersistentDataType.STRING,
                        uuid.toString());

        itemStack.setItemMeta(meta);
    }

    public static void removeUUID(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir())
            return;

        ItemMeta meta = itemStack.getItemMeta();

        if (meta == null)
            return;

        if (meta.getPersistentDataContainer()
                .has(Keys.UNIQUE_ID, PersistentDataType.STRING))
            meta.getPersistentDataContainer().remove(Keys.UNIQUE_ID);

        itemStack.setItemMeta(meta);
    }
}
