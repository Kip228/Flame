package ru.kip.flame.listeners;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import ru.kip.flame.*;
import ru.kip.flame.passive.PassiveAbility;
import ru.kip.flame.components.PassiveComponent;
import ru.kip.flame.item.Item;
import ru.kip.flame.item.Registry;
import ru.kip.flame.passive.PassiveMode;
import ru.kip.flame.passive.Stat;
import ru.kip.flame.passive.StatsManager;
import ru.kip.flame.util.Effect;
import ru.kip.flame.util.Util;

import java.util.Map;

public class PassiveHolder {

    public static void runPassive() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    StatsManager.clearStats(player.getUniqueId());

                    for (ItemStack itemStack : player.getInventory().getContents()) {

                        check(player, itemStack, PassiveMode.INVENTORY);
                    }

                    check(player, player.getInventory().getItemInMainHand(), PassiveMode.HAND);
                    check(player, player.getInventory().getItemInOffHand(), PassiveMode.HAND);

                    for (Map.Entry<Stat, Integer> entry : StatsManager.getStats(player.getUniqueId()).entrySet()) {
                        Effect.giveEffect(
                                player,
                                entry.getKey().getPotionEffect(),
                                entry.getValue()
                        );
                    }
                }
            }
        }.runTaskTimer(Flame.getInstance(), 0L,2L);
    }

    private static void check(Player player, ItemStack itemStack, PassiveMode mode) {
        if (itemStack == null || itemStack.getType().isAir())
            return;

        String id = Util.getId(itemStack);

        if (id == null)
            return;

        Item item = Registry.get(id);

        if (!(item instanceof PassiveComponent component))
            return;

        PassiveAbility ability = component.getPassiveAbility();

        if (ability == null || ability.getMode() != mode)
            return;

        StatsManager.applyStats(player, ability.getStats());
    }
}
