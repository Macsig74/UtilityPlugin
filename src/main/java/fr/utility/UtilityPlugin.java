package fr.utility;

import fr.utility.commands.*;
import fr.utility.listeners.GUIListener;
import fr.utility.utils.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

public class UtilityPlugin extends JavaPlugin {

    private static UtilityPlugin instance;
    private ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;

        // 1. Charger la config
        saveDefaultConfig();
        configManager = new ConfigManager(this);

        // 2. Enregistrer les commandes
        // Note: Assure-toi que les noms de commandes correspondent au plugin.yml / paper-plugin.yml
        getCommand("store").setExecutor(new StoreCommand(this));
        getCommand("discord").setExecutor(new DiscordCommand(this));
        getCommand("media").setExecutor(new MediaCommand(this));
        getCommand("regles").setExecutor(new ReglesCommand(this));
        getCommand("rules").setExecutor(new RulesCommand(this));
        getCommand("soutien").setExecutor(new SoutienCommand(this));

        // 3. Enregistrer les listeners
        getServer().getPluginManager().registerEvents(new GUIListener(this), this);

        getLogger().info("UtilityPlugin (Folia-Ready) activé avec succès!");
    }

    @Override
    public void onDisable() {
        // Optionnel : Nettoyer la map de cooldown pour libérer la mémoire lors d'un reload/arrêt
        StoreCommand.chatCooldown.clear();
        getLogger().info("UtilityPlugin désactivé!");
    }

    public static UtilityPlugin getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
}