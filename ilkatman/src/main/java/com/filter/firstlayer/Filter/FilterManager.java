package com.filter.firstlayer.Filter;
import com.filter.firstlayer.Ana.FirstLayerFilter;
import org.bukkit.configuration.ConfigurationSection;
import java.util.*;
public class FilterManager {
    private FirstLayerFilter plugin;
    private Map<String, List<FilterEntry>> categoryFilters = new HashMap<>();
    public FilterManager(FirstLayerFilter plugin) {
        this.plugin = plugin;
    }
    public void loadFilters() {
        categoryFilters.clear();
        ConfigurationSection firstLayer = plugin.getConfig().getConfigurationSection("ilkkatman");

        if (firstLayer == null) {
            plugin.getLogger().warning("Config  Dosyasında 'ilkkatman bulunamadı iyi bak :D!");
            return;
        }

        for (String category : firstLayer.getKeys(false)) {
            ConfigurationSection categorySection = firstLayer.getConfigurationSection(category);
            if (categorySection == null) continue;

            List<FilterEntry> entries = new ArrayList<>();
            for (String methodKey : categorySection.getKeys(false)) {
                ConfigurationSection methodSection = categorySection.getConfigurationSection(methodKey);
                if (methodSection == null) continue;

                List<String> words = methodSection.getStringList("KelimeDizisi");
                FilterMethod method = parseMethod(methodKey);

                if (method == null) {
                    plugin.getLogger().warning("Bilinmeyen method: " + methodKey + " (" + category + ")");
                    continue;
                }

                entries.add(new FilterEntry(method, words));
            }
            categoryFilters.put(category, entries);
        }
    }
    private FilterMethod parseMethod(String key) {
        try {
            return FilterMethod.valueOf(key.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    public String checkMessage(String message) {
        for (Map.Entry<String, List<FilterEntry>> categoryEntry : categoryFilters.entrySet()) {
            for (FilterEntry entry : categoryEntry.getValue()) {
                if (matches(message, entry)) {
                    return categoryEntry.getKey();
                }
            }
        }
        return null;
    }
    private boolean matches(String message, FilterEntry entry) {
        switch (entry.getMethod()) {
            case EQUALS:   return equalsCheck(message, entry.getWords());
            case CONTAINS: return containsCheck(message, entry.getWords());
            case REGEX:    return regexCheck(message, entry.getWords());
            default:       return false;
        }
    }
    private boolean equalsCheck(String msg, List<String> words) {
        return words.stream().anyMatch(w -> msg.equalsIgnoreCase(w));
    }
    private boolean containsCheck(String msg, List<String> words) {
        String lowerMsg = msg.toLowerCase();
        return words.stream().anyMatch(w -> lowerMsg.contains(w.toLowerCase()));
    }
    private boolean regexCheck(String msg, List<String> words) {
        String normalized = normalize(msg);
        return words.stream().anyMatch(w -> normalized.contains(w.toLowerCase()));
    }
    private String normalize(String input) {
        String s = input.toLowerCase();
        s = leetConvert(s);
        s = s.replaceAll("[^a-z0-9çğıiöşü]", "");
        s = s.replaceAll("(.)\\1+", "$1");
        return s;
    }
    private String leetConvert(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '4': sb.append('a'); break;
                case '3': sb.append('e'); break;
                case '0': sb.append('o'); break;
                case '1': sb.append('i'); break;
                case '5': sb.append('s'); break;
                case '7': sb.append('t'); break;
                case '6': sb.append('g'); break;
                case '8': sb.append('b'); break;
                default:  sb.append(c);
            }
        }
        return sb.toString();
    }
}
