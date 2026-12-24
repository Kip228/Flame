package ru.kip.flame.passive;

import org.bukkit.entity.Player;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class StatsManager {
    private static final Map<UUID, EnumMap<Stat, Integer>> stats = new HashMap<>();

    public static void addStat(UUID uuid, Stat stat, int value) {
        EnumMap<Stat, Integer> playerStats
                = stats.computeIfAbsent(uuid, k -> new EnumMap<>(Stat.class));
        playerStats.merge(stat, value, Integer::sum);
    }

    public static void clearStats(UUID uuid) {
        EnumMap<Stat, Integer> playerStats = stats.get(uuid);

        if (playerStats != null) {
            playerStats.clear();
        }
    }

    public static EnumMap<Stat, Integer> getStats(UUID uuid) {
        return stats.computeIfAbsent(uuid, k -> new EnumMap<>(Stat.class));
    }

    public static void applyStats(Player player, EnumMap<Stat, Integer> playerStats) {
        for (Map.Entry<Stat, Integer> entry : playerStats.entrySet()) {
            StatsManager.addStat(
                    player.getUniqueId(),
                    entry.getKey(),
                    entry.getValue()
            );
        }
    }
}
