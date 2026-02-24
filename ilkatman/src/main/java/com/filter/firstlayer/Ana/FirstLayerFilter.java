package com.filter.firstlayer.Ana;
import com.filter.firstlayer.Filter.FilterManager;
import com.filter.firstlayer.Listener.ChatListener;
import org.bukkit.plugin.java.JavaPlugin;
public class FirstLayerFilter extends JavaPlugin {
    private FilterManager filterManager;
    @Override
    public void onEnable() {
        saveDefaultConfig();
        filterManager = new FilterManager(this);
        filterManager.loadFilters();
        getServer().getPluginManager().registerEvents(new ChatListener(this, filterManager), this);
        getLogger().info("Plugin açıldı.");
    }
    @Override
    public void onDisable() {
        getLogger().info("Plugin kapandı.");
    }
    public FilterManager getFilterManager() {
        return filterManager;
    }
}
