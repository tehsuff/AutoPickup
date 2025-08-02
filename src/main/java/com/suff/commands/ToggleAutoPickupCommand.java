package com.suff.commands;

import com.suff.autopickup.AutoPickup;
import com.suff.autopickup.PlayerPreferences;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ToggleAutoPickupCommand implements CommandExecutor {
    private final PlayerPreferences playerPreferences;

    public ToggleAutoPickupCommand(PlayerPreferences playerPreferences) {
        this.playerPreferences = playerPreferences;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cOnly players can use this command!");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            // Toggle the current state
            boolean newState = !playerPreferences.isAutoPickupEnabled(player);
            playerPreferences.toggleAutoPickup(player, newState);
            player.sendMessage("§aAutoPickup has been " + (newState ? "enabled" : "disabled"));
            return true;
        }

        // Handle specific on/off arguments
        String arg = args[0].toLowerCase();
        switch (arg) {
            case "on":
                playerPreferences.toggleAutoPickup(player, true);
                player.sendMessage("§aAutoPickup has been enabled");
                break;
            case "off":
                playerPreferences.toggleAutoPickup(player, false);
                player.sendMessage("§cAutoPickup has been disabled");
                break;
            default:
                player.sendMessage("§cUsage: /autopickup [on|off]");
                break;
        }

        return true;
    }
}