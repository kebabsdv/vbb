package com.filter.firstlayer.Listener;
import com.filter.firstlayer.Filter.FilterManager;
import com.filter.firstlayer.Ana.FirstLayerFilter;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
public class ChatListener implements Listener {
    private static final String CONFIG_MESSAGE_PATH = "Messages.filtrelendi";
    private static final String DEFAULT_MESSAGE = "&cMesajin engellendi. Kategori: {kategori}";
    private final FirstLayerFilter plugin;
    private final FilterManager filterManager;
    public ChatListener(FirstLayerFilter plugin, FilterManager filterManager) {
        this.plugin = plugin;
        this.filterManager = filterManager;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {
        String msg = event.getMessage();
        String kategori = filterManager.checkMessage(msg);

        if (kategori == null) return;

        event.setCancelled(true);

        String rawMessage = plugin.getConfig().getString(CONFIG_MESSAGE_PATH, DEFAULT_MESSAGE);
        String uyari = ChatColor.translateAlternateColorCodes('&',
                rawMessage.replace("{kategori}", kategori));

        Bukkit.getScheduler().runTask(plugin, () ->
                event.getPlayer().sendMessage(uyari));
    }
}