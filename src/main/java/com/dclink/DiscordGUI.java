
package com.dclink;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class DiscordGUI {

    private final DcLink plugin;

    public DiscordGUI(DcLink plugin) {
        this.plugin = plugin;
    }

    public void open(Player player) {

        DiscordGUIHolder holder = new DiscordGUIHolder();

        String title = plugin.getConfig().getString(
                "gui.title", "&8✦ &5Discord &8✦"
        );

        Inventory inventory = Bukkit.createInventory(
                holder,
                27,
                Component.text(title.replace("&", "§"))
        );

        holder.setInventory(inventory);

        ItemStack filler = createItem(
                Material.PURPLE_STAINED_GLASS_PANE,
                " ",
                List.of()
        );

        for (int slot = 0; slot < 27; slot++) {
            inventory.setItem(slot, filler);
        }

        inventory.setItem(10, createItem(
                Material.WRITABLE_BOOK,
                "&d&lDISCORD COMMUNITY",
                List.of(
                        "&7Join our Discord community!",
                        "&7Chat, updates and announcements.",
                        "",
                        "&bClick to open Discord"
                )
        ));

        inventory.setItem(13, createItem(
                Material.AMETHYST_SHARD,
                "&5&lSERVER DISCORD",
                List.of(
                        "&7Connect with our community.",
                        "",
                        "&fInvite:",
                        "&b" + plugin.getConfig().getString(
                                "discord.link", "Not configured"
                        ),
                        "",
                        "&aClick to open the invite"
                )
        ));

        inventory.setItem(16, createItem(
                Material.CYAN_DYE,
                "&b&lCOPY DISCORD LINK",
                List.of(
                        "&7Get our Discord invite link.",
                        "",
                        "&eClick to receive the link"
                )
        ));

        inventory.setItem(22, createItem(
                Material.BARRIER,
                "&c&lCLOSE",
                List.of("&7Close this menu")
        ));

        player.openInventory(inventory);
    }

    private ItemStack createItem(
            Material material,
            String name,
            List<String> lore) {

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        meta.displayName(Component.text(name.replace("&", "§")));

        meta.lore(lore.stream()
                .map(line -> Component.text(line.replace("&", "§")))
                .toList());

        item.setItemMeta(meta);
        return item;
    }
}
