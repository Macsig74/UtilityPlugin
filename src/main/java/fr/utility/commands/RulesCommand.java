package fr.utility.commands;

import fr.utility.UtilityPlugin;
import fr.utility.utils.ConfigManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class RulesCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public RulesCommand(UtilityPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;

        ConfigManager config = plugin.getConfigManager();


        StoreCommand.chatCooldown.put(player.getUniqueId(), System.currentTimeMillis() + 5000);


        LegacyComponentSerializer serializer = LegacyComponentSerializer.legacyAmpersand();

        String messageText = "&a&l[RULES] &2Cliquez ici pour voir le règlement !";
        String url = "https://votre-site.com/rules";

        Component clickableMessage = serializer.deserialize(messageText)
                .clickEvent(ClickEvent.openUrl(url));

        Component separator = Component.text("§7§m--------------------------------------");
        Component cooldownMsg = serializer.deserialize(config.getLinkCooldownMessage());


        player.sendMessage(separator);
        player.sendMessage(clickableMessage);
        player.sendMessage(cooldownMsg);
        player.sendMessage(separator);

        return true;
    }
}