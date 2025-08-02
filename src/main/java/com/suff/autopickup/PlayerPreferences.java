package com.suff.autopickup;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class PlayerPreferences {
    private final AutoPickup plugin;
    private final Set<UUID> disabledPlayers = new HashSet<>();
    private boolean enabledByDefault;

    public PlayerPreferences(AutoPickup plugin) {
        this.plugin = plugin;
        loadConfig();
    }

    private void loadConfig() {
        FileConfiguration config = plugin.getConfig();
        enabledByDefault = config.getBoolean("enabled-by-default", true);
    }

    public boolean isAutoPickupEnabled(Player player) {
        return !disabledPlayers.contains(player.getUniqueId());
    }

    public void toggleAutoPickup(Player player, boolean enabled) {
        if (enabled) {
            disabledPlayers.remove(player.getUniqueId());
        } else {
            disabledPlayers.add(player.getUniqueId());
        }
    }

    public void saveConfig() {
        FileConfiguration config = plugin.getConfig();
        config.set("enabled-by-default", enabledByDefault);
        plugin.saveConfig();
    }
}