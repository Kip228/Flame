package ru.kip.flame.listeners;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import ru.kip.flame.*;
import ru.kip.flame.components.PassiveComponent;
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
                        if (itemStack == null)
                            continue;

                        String id = Util.getId(itemStack);

                        if (id == null)
                            continue;

                        Item item = Registry.get(id);

                        if (item == null)
                            continue;

                        if (item instanceof PassiveComponent component) {
                            PassiveAbility ability = component.getPassiveAbility();

                            if (ability.getMode() == PassiveMode.INVENTORY) {

                                StatsManager.applyStats(player, ability.getStats());
                            } else if (ability.getMode() == PassiveMode.HAND) {
                                if (itemStack.equals(player.getInventory().getItemInMainHand())
                                        || itemStack.equals(player.getInventory().getItemInOffHand())) {
                                    StatsManager.applyStats(player, ability.getStats());
                                }
                            }
                        }
                    }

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
}
