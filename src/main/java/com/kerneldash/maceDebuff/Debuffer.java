package com.kerneldash.maceDebuff;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;

public class Debuffer implements Listener {
    double maxDamage = 64;
    int cooldownTime = 8; // In seconds

    @EventHandler
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        // Only players
        if (!(event.getDamager() instanceof Player player)) {
            return;
        }

        ItemStack item = player.getInventory().getItemInMainHand();

        // Check if entity is holding mace
        if (item.getType() != Material.MACE) {
            return;
        }

        if (player.hasCooldown(Material.MACE)) {
            event.setCancelled(true);
            double secondsLeft = player.getCooldown(Material.MACE) / 20.0;
            player.sendActionBar("§cMace is on cooldown! (" + secondsLeft + "s left)");
            return;
        }

        // Start cooldown on hit
        if (event.getDamage() > maxDamage) {
            event.setDamage(maxDamage);
        }

        item.removeEnchantment(Enchantment.DENSITY);
        item.removeEnchantment(Enchantment.WIND_BURST);
        item.removeEnchantment(Enchantment.BREACH);

        player.setCooldown(Material.MACE, cooldownTime * 20);
    }

    @EventHandler
    public void onItemHeld(PlayerItemHeldEvent event) {
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItem(event.getNewSlot());

        if (item == null) return;

        if (item.getType() == Material.MACE) {
            item.removeEnchantment(Enchantment.DENSITY);
            item.removeEnchantment(Enchantment.WIND_BURST);
            item.removeEnchantment(Enchantment.BREACH);
        }
    }
}