package ru.kip.flame.abilities;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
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
import ru.kip.flame.util.Point;
import ru.kip.flame.util.Trajectory;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class FireCharge extends Ability {
    private final double velocity; // blocks per tick
    private final int time; // ticks
    private final double radius; // blocks
    private final double damage; // hp
    private final int fireDuration; // ticks
    private final double power;
    private final int saturation; // count of particles
    private final float volume;

    public FireCharge(
            String level,
            double velocity, int time, double radius,
            double damage, int fireDuration, long cooldown,
            double power, int saturation, float volume
            ) {
        MiniMessage mm = MiniMessage.miniMessage();

        super(
                mm.deserialize("<!italic><grey>~ Fire charge <lvl> ~",
                        Placeholder.unparsed("lvl", level)),
                List.of(
                        mm.deserialize("<!italic><dark_grey>Launches a fiery spark on right-click"),
                        mm.deserialize("<!italic><dark_grey>Ignites the target on hit"),
                        Component.empty(),
                        mm.deserialize("<!italic><dark_grey>Damage: <damage> hp",
                                Placeholder.unparsed("damage", String.valueOf(damage))),
                        mm.deserialize("<!italic><dark_grey>Distance: <distance> blocks",
                                Placeholder.unparsed("distance", String.valueOf(time * velocity))),
                        mm.deserialize("<!italic><dark_grey>Cooldown: <cooldown> s",
                                Placeholder.unparsed("cooldown", String.valueOf(cooldown / 1000))),
                        mm.deserialize("<!italic><dark_grey>Fire duration: <fire> s",
                                Placeholder.unparsed("fire", String.valueOf(fireDuration))),
                        Component.empty()
                ),
                cooldown
        );

        this.velocity = velocity;
        this.time = time;
        this.radius = radius;
        this.damage = damage;
        this.fireDuration = fireDuration;
        this.power = power;
        this.saturation = saturation;
        this.volume = volume;
    }

    @Override
    public void use(Player player) {
        final double phase = ThreadLocalRandom.current().nextDouble(-3.0, 3.0);

        Location location = player.getEyeLocation();
        Vector direction = location.getDirection().clone().normalize();

        Vector vectorWorldUp = new Vector(0, 1, 0);
        if (Math.abs(direction.getY()) > 0.999)
            vectorWorldUp = new Vector(1, 0, 0);

        Vector vectorRight = direction.getCrossProduct(vectorWorldUp).normalize();
        Vector vectorUp = vectorRight.getCrossProduct(direction).normalize();

        player.getWorld().playSound(location, Sound.ITEM_FIRECHARGE_USE, volume, 1);

        new BukkitRunnable() {
            final Location curentLocation = location.clone()
                    .add(direction.clone().multiply(0.3));
            int step = 0;

            @Override
            public void run() {

                if (step >= time) {
                    this.cancel();
                    return;
                }

                curentLocation.add(direction.clone().multiply(velocity));

                Point point = Trajectory.getFireTrajectory(step, phase, power);

                Location finalLocation = curentLocation.clone()
                        .add(vectorRight.clone().multiply(point.x()))
                        .add(vectorUp.clone().multiply(point.y()));

                finalLocation.getWorld().spawnParticle(
                        Particle.FLAME,
                        finalLocation,
                        saturation,
                        radius, radius, radius,
                        0
                );

                for (Entity entity : finalLocation.getWorld().getNearbyEntities(finalLocation,
                        radius, radius, radius)) {
                    if (entity instanceof LivingEntity target && entity != player) {

                        target.damage(damage, player);
                        target.setFireTicks(fireDuration);
                        target.getWorld().spawnParticle(
                                Particle.LAVA,
                                finalLocation,
                                saturation * 8,
                                radius * 2, radius * 2, radius * 2,
                                power / 10
                        );

                        target.getWorld().playSound(
                                finalLocation,
                                Sound.BLOCK_FIRE_EXTINGUISH,
                                volume,
                                1
                        );
                        return;
                    }
                }

                if (!finalLocation.getBlock().isPassable()) {
                    finalLocation.getWorld().spawnParticle(
                            Particle.LAVA,
                            finalLocation,
                            saturation * 8,
                            radius * 2, radius * 2, radius * 2,
                            power / 10
                    );
                    finalLocation.getWorld().playSound(
                            finalLocation,
                            Sound.BLOCK_FIRE_EXTINGUISH,
                            volume,
                            1
                    );
                    this.cancel();
                    return;
                }

                step++;
            }
        }.runTaskTimer(Flame.getInstance(), 0L, 1L);
    }
}
