package me.kereswedhen.portalutils;

import me.kereswedhen.portalutils.listeners.PortalListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class PortalUtils extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(new PortalListener(), this);
        getLogger().info(this + " has been enabled!");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
