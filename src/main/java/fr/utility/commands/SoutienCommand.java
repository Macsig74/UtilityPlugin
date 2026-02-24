package fr.utility.commands;

import fr.utility.UtilityPlugin;
import fr.utility.utils.ConfigManager;
import fr.utility.utils.GUIBuilder;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

public class SoutienCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public SoutienCommand(UtilityPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cCette commande ne peut être exécutée que par un joueur!");
            return true;
        }

        ConfigManager config = plugin.getConfigManager();


        Inventory gui = GUIBuilder.createGUI(
                config.getSoutienTitle(),
                config.getSoutienItemName(),
                config.getSoutienItemLore(),
                config.getSoutienItemMaterial()
        );


        player.getScheduler().run(plugin, task -> {
            player.openInventory(gui);
        }, null);

        return true;
    }
}