package ru.kip.flame.abilities;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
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

import java.util.List;

public class FireChargeSecond extends Ability {

    public FireChargeSecond() {
        MiniMessage mm = MiniMessage.miniMessage();

        super(
                mm.deserialize("<!italic><grey>~ Fire charge II ~"),
                List.of(
                        mm.deserialize("<!italic><dark_grey>Launches a fiery spark on right-click"),
                        mm.deserialize("<!italic><dark_grey>Ignites the target on hit"),
                        Component.empty(),
                        mm.deserialize("<!italic><dark_grey>Damage: 3 hp"),
                        mm.deserialize("<!italic><dark_grey>Distance: 6 blocks"),
                        mm.deserialize("<!italic><dark_grey>Cooldown: 5 s"),
                        mm.deserialize("<!italic><dark_grey>Fire duration: 4 s"),
                        Component.empty()
                ),
                5000L
        );
    }

    @Override
    public void use(Player player) {

        Location location = player.getEyeLocation();
        Vector direction = player.getEyeLocation().getDirection().normalize().multiply(0.15F);

        player.getWorld().playSound(location, Sound.ENTITY_BLAZE_SHOOT, 0.3F, 1);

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

                        target.damage(3, player);
                        target.setFireTicks(80);
                        target.getWorld().spawnParticle(Particle.EXPLOSION,
                                currentLocation,
                                1,
                                0, 0, 0,
                                0);

                        target.getWorld().playSound(currentLocation,
                                Sound.ENTITY_GENERIC_EXPLODE,
                                0.3F,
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
                            0.3F,
                            1);
                    this.cancel();
                    return;
                }

                step ++;
            }

        }.runTaskTimer(Flame.getInstance(), 0L, 1L);
    }
}
