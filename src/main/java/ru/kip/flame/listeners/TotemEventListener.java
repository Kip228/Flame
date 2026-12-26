package ru.kip.flame.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import ru.kip.flame.ability.TotemAbility;
import ru.kip.flame.components.TotemComponent;
import ru.kip.flame.item.Item;
import ru.kip.flame.item.Registry;
import ru.kip.flame.util.Util;

public class TotemEventListener implements org.bukkit.event.Listener {

    @EventHandler
    public void onTotemUse(EntityResurrectEvent event) {

        if (!(event.getEntity() instanceof Player player))
            return;

        EquipmentSlot hand = event.getHand();

        ItemStack itemStack = null;

        if (hand == EquipmentSlot.OFF_HAND) {
            itemStack = player.getInventory().getItemInOffHand();
        } else if (hand == EquipmentSlot.HAND) {
            itemStack = player.getInventory().getItemInMainHand();
        }

        if (itemStack == null)
            return;

        String id = Util.getId(itemStack);

        if (id == null)
            return;

        Item item = Registry.get(id);

        if (item == null)
            return;

        if (!(item instanceof TotemComponent component))
            return;

        event.setCancelled(true);

        TotemAbility ability = component.getTotemAbility();

        if (ability == null)
            return;

        ability.use(player);
    }
}
