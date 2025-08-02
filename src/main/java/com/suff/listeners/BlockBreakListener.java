package com.suff.listeners;

import com.suff.autopickup.PlayerPreferences;
import org.bukkit.GameMode;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class BlockBreakListener implements Listener {
    private final PlayerPreferences playerPreferences;

    public BlockBreakListener(PlayerPreferences playerPreferences) {
        this.playerPreferences = playerPreferences;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();

        // Skip if player is in creative or auto-pickup is disabled
        if (player.getGameMode() == GameMode.CREATIVE ||
                !playerPreferences.isAutoPickupEnabled(player)) {
            return;
        }

        // Cancel normal block drops
        event.setDropItems(false);

        // Add items directly to inventory
        for (ItemStack item : block.getDrops(player.getInventory().getItemInMainHand())) {
            player.getInventory().addItem(item).values().forEach(leftover -> {
                player.getWorld().dropItemNaturally(player.getLocation(), leftover);
            });
        }
    }
}