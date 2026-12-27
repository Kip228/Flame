package ru.kip.flame.listeners;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.JoinConfiguration;
import net.kyori.adventure.text.event.HoverEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import ru.kip.flame.components.*;
import ru.kip.flame.item.Item;
import ru.kip.flame.item.Registry;
import ru.kip.flame.util.Util;

public class ItemInstructionListener implements org.bukkit.event.Listener {
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player))
            return;

        if (!(event.isShiftClick()))
            return;

        ItemStack itemStack = event.getCurrentItem();

        if (itemStack == null)
            return;

        String id = Util.getId(itemStack);

        if (id == null)
            return;

        Item item = Registry.get(id);

        if (item == null)
            return;

        event.setCancelled(true);

        if (item instanceof LeftClickComponent component) {
            Component name = component.getLeftAbility().getName();
            player.sendMessage(name.hoverEvent(HoverEvent.showText(
                    Component.join(JoinConfiguration.newlines(), component.getLeftAbility().getLore())))
            );
        }

        if (item instanceof RightClickComponent component) {
            Component name = component.getRightAbility().getName();
            player.sendMessage(name.hoverEvent(HoverEvent.showText(
                    Component.join(JoinConfiguration.newlines(), component.getRightAbility().getLore())))
            );
        }

        if (item instanceof AttackComponent component) {
            Component name = component.getAttackAbility().getName();
            player.sendMessage(name.hoverEvent(HoverEvent.showText(
                    Component.join(JoinConfiguration.newlines(), component.getAttackAbility().getLore())))
            );
        }

        if (item instanceof TotemComponent component) {
            Component name = component.getTotemAbility().getName();
            player.sendMessage(name.hoverEvent(HoverEvent.showText(
                    Component.join(JoinConfiguration.newlines(), component.getTotemAbility().getLore())))
            );
        }

        if (item instanceof PassiveComponent component) {
            Component name = component.getPassiveAbility().getName();
            player.sendMessage(name.hoverEvent(HoverEvent.showText(
                    Component.join(JoinConfiguration.newlines(), component.getPassiveAbility().getLore())))
            );
        }
    }
}
