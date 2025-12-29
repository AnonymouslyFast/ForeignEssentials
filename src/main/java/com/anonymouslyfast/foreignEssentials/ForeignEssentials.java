package com.anonymouslyfast.foreignEssentials;

import com.anonymouslyfast.foreignCore.ForeignCore;
import com.anonymouslyfast.foreignCore.storage.PluginDataSet;
import com.anonymouslyfast.foreignCore.storage.StorageManager;
import com.anonymouslyfast.foreignEssentials.commands.GameModeCommands;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;

public final class ForeignEssentials extends JavaPlugin {

    private StorageManager storageManager;
    private PluginDataSet pluginDataSet;

    @Override
    public void onEnable() {
        // Checking for core plugin
        Plugin corePlugin = Bukkit.getPluginManager().getPlugin("ForeignCore");
        if (corePlugin == null || !corePlugin.isEnabled()) {
            throw new IllegalStateException("ForeignCore is not enabled, or is not installed.");
        }

        // Setting up CorePlugin & PluginDataSet
        storageManager = ForeignCore.getInstance().getStorageManager();
        final String PLUGIN_NAME = this.getName().toLowerCase(Locale.ROOT);
        pluginDataSet = storageManager.getPluginDataSet(PLUGIN_NAME);
        if (pluginDataSet == null) { // No plugin dataset in cache.
            pluginDataSet = new PluginDataSet(PLUGIN_NAME);
            storageManager.addToPluginDataCache(pluginDataSet);
        }

        new GameModeCommands().registerCommands();

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
