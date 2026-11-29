
package com.dclink;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class DcLink extends JavaPlugin {

    private DiscordGUI discordGUI;
    private AnnouncementManager announcementManager;

    @Override
    public void onEnable() {

        saveDefaultConfig();

        discordGUI = new DiscordGUI(this);

        getCommand("discord").setExecutor(new DiscordCommand(this));

        Bukkit.getPluginManager().registerEvents(
                new DiscordGUIListener(this), this
        );

        announcementManager = new AnnouncementManager(this);
        announcementManager.start();

        getLogger().info("DcLink v2.0.0 enabled!");
    }

    @Override
    public void onDisable() {
        if (announcementManager != null) {
            announcementManager.stop();
        }

        getLogger().info("DcLink disabled!");
    }

    public DiscordGUI getDiscordGUI() {
        return discordGUI;
    }

    public void reloadDcLink() {
        reloadConfig();

        if (announcementManager != null) {
            announcementManager.restart();
        }
    }
}
