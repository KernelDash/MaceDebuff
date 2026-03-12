package com.kerneldash.maceDebuff;

import org.bukkit.plugin.java.JavaPlugin;

public final class MaceDebuff extends JavaPlugin {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new Debuffer(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
