package ru.kip.flame.abilities;

import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import ru.kip.flame.Flame;
import ru.kip.flame.ability.Ability;

public class FireChargeFirst extends Ability {

    public FireChargeFirst() {
        super(5000L);
    }

    @Override
    public void use(Player player) {

        Location location = player.getEyeLocation();
        Vector direction = player.getEyeLocation().getDirection().normalize().multiply(0.1F);

        player.getWorld().playSound(location, Sound.ENTITY_BLAZE_SHOOT, 0.2F, 1);

        new BukkitRunnable() {
            final Location currentLocation = location.clone();
            int step = 0;

            @Override
            public void run() {
                if (step >= 40) {
                    this.cancel();
                    return;
                }

                currentLocation.add(direction);
                currentLocation.getWorld().spawnParticle(
                        Particle.FLAME,
                        currentLocation,
                        2,
                        0.2, 0.2, 0.2,
                        0
                        );

                for (Entity entity : currentLocation.getWorld().getNearbyEntities(currentLocation,
                        0.2, 0.2, 0.2)) {
                    if (entity instanceof LivingEntity target && entity != player) {

                        target.damage(2, player);
                        target.setFireTicks(40);
                        target.getWorld().spawnParticle(Particle.EXPLOSION,
                                currentLocation,
                                1,
                                0, 0, 0,
                                0);

                        target.getWorld().playSound(currentLocation,
                                Sound.ENTITY_GENERIC_EXPLODE,
                                0.2F,
                                1);
                        this.cancel();
                        return;
                    }
                }

                if (!currentLocation.getBlock().isPassable()) {
                    currentLocation.getWorld().spawnParticle(Particle.EXPLOSION,
                            currentLocation,
                            1,
                            0, 0, 0,
                            0);
                    currentLocation.getWorld().playSound(currentLocation,
                            Sound.ENTITY_GENERIC_EXPLODE,
                            0.2F,
                            1);
                    this.cancel();
                    return;
                }

                step ++;
            }

        }.runTaskTimer(Flame.getInstance(), 0L, 1L);
    }
}
