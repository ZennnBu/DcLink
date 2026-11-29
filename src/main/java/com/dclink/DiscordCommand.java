
package com.dclink;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class DiscordCommand implements CommandExecutor {

    private final DcLink plugin;

    public DiscordCommand(DcLink plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args) {

        if (args.length == 0) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("Only players can open the Discord GUI.");
                return true;
            }

            String message = plugin.getConfig().getString(
                    "discord.message",
                    "&dJoin our Discord community!"
            );

            player.sendMessage(
                    LegacyComponentSerializer.legacyAmpersand()
                            .deserialize(message)
            );

            plugin.getDiscordGUI().open(player);
            return true;
        }

        if (!sender.hasPermission("dclink.admin")) {
            sender.sendMessage(color("&cYou don't have permission."));
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            plugin.reloadDcLink();
            sender.sendMessage(color("&aDcLink configuration reloaded!"));
            return true;
        }

        if (args.length == 4
                && args[0].equalsIgnoreCase("anc")
                && args[1].equalsIgnoreCase("time")
                && args[2].equalsIgnoreCase("set")) {

            try {
                int seconds = Integer.parseInt(args[3]);

                if (seconds < 1) {
                    sender.sendMessage(color("&cTime must be at least 1 second."));
                    return true;
                }

                plugin.getConfig().set("announcement.interval", seconds);
                plugin.saveConfig();
                plugin.reloadDcLink();

                sender.sendMessage(color("&aAnnouncement interval updated!"));

            } catch (NumberFormatException exception) {
                sender.sendMessage(color("&cEnter a valid number."));
            }

            return true;
        }

        if (args.length >= 3 && args[1].equalsIgnoreCase("set")) {

            String value = String.join(" ",
                    Arrays.copyOfRange(args, 2, args.length));

            switch (args[0].toLowerCase()) {

                case "link" -> {
                    plugin.getConfig().set("discord.link", value);
                    plugin.saveConfig();
                    sender.sendMessage(color("&aDiscord link updated!"));
                }

                case "msg" -> {
                    plugin.getConfig().set("discord.message", value);
                    plugin.saveConfig();
                    sender.sendMessage(color("&aDiscord message updated!"));
                }

                case "anc" -> {
                    plugin.getConfig().set("announcement.message", value);
                    plugin.saveConfig();
                    sender.sendMessage(color("&aAnnouncement message updated!"));
                }

                default -> sender.sendMessage(color("&cUnknown setting."));
            }

            return true;
        }

        sender.sendMessage(color("&d&lDcLink Admin Commands"));
        sender.sendMessage(color("&f/discord"));
        sender.sendMessage(color("&f/discord link set <url>"));
        sender.sendMessage(color("&f/discord msg set <message>"));
        sender.sendMessage(color("&f/discord anc set <message>"));
        sender.sendMessage(color("&f/discord anc time set <seconds>"));
        sender.sendMessage(color("&f/discord reload"));

        return true;
    }

    private String color(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}
