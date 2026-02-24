package fr.utility.utils;

import fr.utility.UtilityPlugin;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigManager {

    private final UtilityPlugin plugin;
    private FileConfiguration config;

    public ConfigManager(UtilityPlugin plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();
    }

    public void reload() {
        plugin.reloadConfig();
        this.config = plugin.getConfig();
    }

    private String getString(String path, String def) {
        return config.getString(path, def);
    }


    public String getDateFormat() {
        return getString("settings.date-format", "dd/MM/yyyy HH:mm");
    }

    public String getLinkCooldownMessage() {
        return getString("settings.link-cooldown-message", "&c⚠ Veuillez patienter avant de cliquer à nouveau !");
    }


    public String getStoreURL() {
        return getString("store.url", "store.aotsmp.net");
    }

    public String getStoreTitle() {
        return getString("store.gui-title", "&6&lBOUTIQUE");
    }

    public String getStoreItemName() {
        return getString("store.item.name", "&6&lBoutique");
    }

    public String getStoreItemLore() {
        return getString("store.item.lore", "&7Cliquez pour ouvrir");
    }

    public String getStoreItemMaterial() {
        return getString("store.item.material", "EMERALD");
    }


    public String getDiscordURL() {
        return getString("discord.url", "discord.gg/aotsmp");
    }

    public String getDiscordTitle() {
        return getString("discord.gui-title", "&9&lDISCORD");
    }

    public String getDiscordItemName() {
        return getString("discord.item.name", "&9&lDiscord");
    }

    public String getDiscordItemLore() {
        return getString("discord.item.lore", "&7Rejoignez-nous");
    }

    public String getDiscordItemMaterial() {
        return getString("discord.item.material", "BLUE_BANNER");
    }


    public String getRulesTitle() {
        return getString("rules.gui-title", "&a&lRULES");
    }

    public String getRulesItemName() {
        return getString("rules.item.name", "&a&lRules");
    }

    public String getRulesItemLore() {
        return getString("rules.item.lore", "&71. No cheat");
    }

    public String getRulesItemMaterial() {
        return getString("rules.item.material", "WRITTEN_BOOK");
    }

    public String getReglesTitle() {
        return getString("regles.gui-title", "&a&lRÈGLES");
    }

    public String getReglesItemName() {
        return getString("regles.item.name", "&a&lRègles");
    }

    public String getReglesItemLore() {
        return getString("regles.item.lore", "&71. Pas de cheat");
    }

    public String getReglesItemMaterial() {
        return getString("regles.item.material", "BOOK");
    }


    public String getSoutienTitle() {
        return getString("soutien.gui-title", "&c&lMEDIA");
    }

    public String getSoutienItemName() {
        return getString("soutien.item.name", "&c&lRéseaux");
    }

    public String getSoutienItemLore() {
        return getString("soutien.item.lore", "&7Suivez-nous !");
    }

    public String getSoutienItemMaterial() {
        return getString("soutien.item.material", "COMPASS");
    }


    public String getMediaTitle() {
        return getString("media.gui-title", "&c&lMEDIA");
    }

    public String getMediaItemName() {
        return getString("media.item.name", "&c&lRéseaux");
    }

    public String getMediaItemLore() {
        return getString("media.item.lore", "&7Suivez-nous !");
    }

    public String getMediaItemMaterial() {
        return getString("media.item.material", "COMPASS");
    }

    public String getBlockedChatAlert() {
        return getString("settings.blocked-chat-alert", "&c⚠ Vous parlez trop vite !");
    }

}