
package com.dclink;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class DiscordGUIListener implements Listener {

    private final DcLink plugin;

    public DiscordGUIListener(DcLink plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {

        if (!(event.getView().getTopInventory().getHolder()
                instanceof DiscordGUIHolder)) {
            return;
        }

        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        if (event.getClickedInventory() != event.getView().getTopInventory()) {
            return;
        }

        String link = plugin.getConfig().getString(
                "discord.link", "https://discord.com"
        );

        switch (event.getRawSlot()) {

            case 10 -> {
                player.closeInventory();
                player.sendMessage(
                        Component.text("✦ OPEN DISCORD ✦")
                                .color(NamedTextColor.AQUA)
                                .clickEvent(ClickEvent.openUrl(link))
                );
                player.sendMessage(Component.text(
                        "Click the message above to join!"
                ).color(NamedTextColor.GRAY));
            }

            case 13 -> {
                player.closeInventory();
                player.sendMessage(
                        Component.text("Discord Invite: ")
                                .color(NamedTextColor.LIGHT_PURPLE)
                                .append(Component.text(link)
                                        .color(NamedTextColor.AQUA)
                                        .clickEvent(ClickEvent.openUrl(link)))
                );
            }

            case 16 -> {
                player.closeInventory();
                player.sendMessage(
                        Component.text("✦ COPY DISCORD LINK ✦")
                                .color(NamedTextColor.AQUA)
                                .clickEvent(ClickEvent.copyToClipboard(link))
                );
                player.sendMessage(Component.text(
                        "Click the message above to copy the link!"
                ).color(NamedTextColor.GRAY));
            }

            case 22 -> player.closeInventory();
        }
    }
}
