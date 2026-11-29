
package com.dclink;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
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

        if (seconds < 1) {
            plugin.getLogger().warning(
                    "Announcement interval must be greater than zero!"
            );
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
                "Discord announcements started: " + seconds + " seconds."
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

        String link = plugin.getConfig().getString(
                "discord.link",
                "https://discord.com"
        );

        String message = plugin.getConfig().getString(
                "announcement.message",
                "&d&lDISCORD &8» &fJoin our Discord community!"
        );

        message = message.replace("%discord%", link);

        Component announcement =
                LegacyComponentSerializer.legacyAmpersand()
                        .deserialize(message);

        Component openButton = Component.text(
                "[ OPEN DISCORD ]",
                NamedTextColor.AQUA
        ).clickEvent(ClickEvent.openUrl(link));

        Component copyButton = Component.text(
                "[ COPY LINK ]",
                NamedTextColor.LIGHT_PURPLE
        ).clickEvent(ClickEvent.copyToClipboard(link));

        Bukkit.broadcast(announcement);
        Bukkit.broadcast(
                openButton.append(Component.space()).append(copyButton)
        );
    }
}
