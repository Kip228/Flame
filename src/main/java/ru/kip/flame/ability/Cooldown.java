package ru.kip.flame.ability;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Cooldown {

    private static final Map<UUID, Long> cooldowns = new HashMap<>();

    public static void setCooldown(UUID uuid, long time) {
        cooldowns.put(uuid, System.currentTimeMillis() + time);
    }

    public static boolean isOnCooldown(UUID uuid) {

        Long endTime = cooldowns.get(uuid);

        if (endTime == null)
            return false;

        if (System.currentTimeMillis() >= endTime) {
            cooldowns.remove(uuid);
        }

        return System.currentTimeMillis() < endTime;
    }

    public static void removeCooldown(UUID uuid) {
        cooldowns.remove(uuid);
    }
}
