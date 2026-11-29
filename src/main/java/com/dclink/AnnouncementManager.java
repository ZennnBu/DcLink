
package com.dclink;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.scheduler.BukkitTask;

public class AnnouncementManager {

    private final DcLink plugin;
    private BukkitTask task;

    public AnnouncementManager(DcLink plugin) {
        this.plugin = plugin;
    }

    public void start() {
        stop();

        if (!plugin.getConfig().getBoolean("announcement.enabled", true)) {
            return;
        }

        long seconds = plugin.getConfig().getLong(
                "announcement.interval", 300
        );

        if (seconds < 1 || seconds > Long.MAX_VALUE / 20) {
            plugin.getLogger().warning("Invalid announcement interval!");
            return;
        }

        long ticks = seconds * 20L;

        task = Bukkit.getScheduler().runTaskTimer(
                plugin,
                this::broadcastAnnouncement,
                ticks,
                ticks
        );

        plugin.getLogger().info(
                "Discord announcements started: " + seconds + " seconds"
        );
    }

    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }

    public void restart() {
        start();
    }

    private void broadcastAnnouncement() {

        String message = plugin.getConfig().getString(
                "announcement.message",
                "&dJoin our Discord community!"
        );

        String link = plugin.getConfig().getString(
                "discord.link",
                "https://discord.gg/yourinvite"
        );

        Bukkit.broadcastMessage(
                ChatColor.translateAlternateColorCodes('&', message)
        );

        Component open = Component.text(
                "[ OPEN DISCORD ]", NamedTextColor.AQUA
        ).clickEvent(ClickEvent.openUrl(link));

        Component copy = Component.text(
                "[ COPY LINK ]", NamedTextColor.LIGHT_PURPLE
        ).clickEvent(ClickEvent.copyToClipboard(link));

        Bukkit.broadcast(open);
        Bukkit.broadcast(copy);
    }
}
