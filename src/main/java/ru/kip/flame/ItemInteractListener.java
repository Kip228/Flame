package ru.kip.flame;

import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;

public class ItemInteractListener implements org.bukkit.event.Listener {

    @EventHandler
    public void onClick(PlayerInteractEvent event) {}

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent event) {}
}
