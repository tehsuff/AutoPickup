package com.suff.autopickup;

import com.suff.commands.CommandManager;
import org.bukkit.plugin.java.JavaPlugin;

public class AutoPickup extends JavaPlugin {
    private static AutoPickup instance;
    private PlayerPreferences playerPreferences;

    @Override
    public void onEnable() {
        instance = this;
        playerPreferences = new PlayerPreferences(this);

        // Register commands
        new CommandManager(this);

        // Register events
        getServer().getPluginManager().registerEvents(new com.suff.listeners.BlockBreakListener(playerPreferences), this);

        // Save default config if it doesn't exist
        saveDefaultConfig();

        getLogger().info("AutoPickup enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("AutoPickup disabled!");
    }

    public static AutoPickup getInstance() {
        return instance;
    }

    public PlayerPreferences getPlayerPreferences() {
        return playerPreferences;
    }
}