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

public class ReglesCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public ReglesCommand(UtilityPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        // Utilisation du pattern matching (Java 16+) pour éviter le cast manuel
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cCette commande ne peut être exécutée que par un joueur!");
            return true;
        }

        ConfigManager config = plugin.getConfigManager();


        Inventory gui = GUIBuilder.createGUI(
                config.getReglesTitle(),
                config.getReglesItemName(),
                config.getReglesItemLore(),
                config.getReglesItemMaterial()
        );


        player.getScheduler().run(plugin, task -> {
            player.openInventory(gui);
        }, null);

        return true;
    }
}