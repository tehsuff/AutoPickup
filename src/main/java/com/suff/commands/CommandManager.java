package com.suff.commands;

import com.suff.autopickup.AutoPickup;
import com.suff.autopickup.PlayerPreferences;
import org.bukkit.command.PluginCommand;

public class CommandManager {
    private final AutoPickup plugin;

    public CommandManager(AutoPickup plugin) {
        this.plugin = plugin;
        registerCommands();
    }

    private void registerCommands() {
        PlayerPreferences prefs = plugin.getPlayerPreferences();
        PluginCommand autopickupCmd = plugin.getCommand("autopickup");

        if (autopickupCmd != null) {
            autopickupCmd.setExecutor(new com.suff.commands.ToggleAutoPickupCommand(prefs));
        }
    }
}