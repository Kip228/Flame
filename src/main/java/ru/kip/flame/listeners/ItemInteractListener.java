package ru.kip.flame.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import ru.kip.flame.ability.Cooldown;
import ru.kip.flame.item.Item;
import ru.kip.flame.item.Registry;
import ru.kip.flame.components.AttackComponent;
import ru.kip.flame.components.LeftClickComponent;
import ru.kip.flame.components.RightClickComponent;
import ru.kip.flame.util.Util;

import java.util.UUID;

public class ItemInteractListener implements org.bukkit.event.Listener {

    @EventHandler
    public void onClick(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack itemStack = event.getItem();

        if (itemStack == null)
            return;
        String id = Util.getId(itemStack);

        if (id == null)
            return;
        Item item = Registry.get(id);

        if (item == null)
            return;

        UUID uuid = Util.getUUID(itemStack);

        if (uuid == null) {
            Util.giveUUID(itemStack);
            uuid = Util.getUUID(itemStack);
        }
        if (uuid == null)
            return;

        if (Cooldown.isOnCooldown(uuid))
            return;

        if (event.getAction() == Action.LEFT_CLICK_AIR ||
            event.getAction() == Action.LEFT_CLICK_BLOCK) {
            if (item instanceof LeftClickComponent component) {
                player.swingMainHand();

                Cooldown.setCooldown(uuid, component.getLeftAbility().getCooldown());
                component.getLeftAbility().use(player);
            }
        }

        if (event.getAction() == Action.RIGHT_CLICK_AIR ||
        event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (item instanceof RightClickComponent component) {

                if (event.getHand() == EquipmentSlot.HAND) {
                    player.swingMainHand();
                } else {
                    player.swingOffHand();
                }

                Cooldown.setCooldown(uuid, component.getRightAbility().getCooldown());
                component.getRightAbility().use(player);
            }
        }
    }

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player))
            return;

        ItemStack itemStack = player.getInventory().getItemInMainHand();
        String id = Util.getId(itemStack);

        if (id == null)
            return;
        Item item = Registry.get(id);

        if (item == null)
            return;

        UUID uuid = Util.getUUID(itemStack);

        if (uuid == null) {
            Util.giveUUID(itemStack);
            uuid = Util.getUUID(itemStack);
        }
        if (uuid == null)
            return;

        if (Cooldown.isOnCooldown(uuid))
            return;

        if (item instanceof AttackComponent component) {
            Cooldown.setCooldown(uuid, component.getAttackAbility().getCooldown());
            component.getAttackAbility().use(player, event.getEntity());
        } else if (item instanceof LeftClickComponent component) {
            Cooldown.setCooldown(uuid, component.getLeftAbility().getCooldown());
            component.getLeftAbility().use(player);
        }
    }
}
