package ru.kip.flame.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import ru.kip.flame.ability.Cooldown;
import ru.kip.flame.item.Item;
import ru.kip.flame.item.Registry;
import ru.kip.flame.util.Util;

import java.util.UUID;

public class RecipeCheckerUUID implements Listener {
    @EventHandler
    public void onClick(InventoryClickEvent event) {

        if (!(event.getWhoClicked() instanceof Player player))
            return;

        Inventory clickedInventory = event.getClickedInventory();
        if (clickedInventory == null)
            return;

        ItemStack clickedItem = event.getCurrentItem();
        if (clickedItem == null || clickedItem.getType().isAir())
            return;

        String id = Util.getId(clickedItem);

        if (id == null)
            return;

        Item item = Registry.get(id);

        if (item == null)
            return;

        UUID uuid = Util.getUUID(clickedItem);
        if (uuid == null)
            return;

        if (Cooldown.isOnCooldown(uuid))
            return;

        Util.removeUUID(clickedItem);
        Cooldown.removeCooldown(uuid);
    }
}
