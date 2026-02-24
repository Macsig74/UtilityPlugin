package fr.utility.commands;

import fr.utility.UtilityPlugin;
import fr.utility.utils.ConfigManager;
import net.kyori.adventure.text.Component;

import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class DiscordCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public DiscordCommand(UtilityPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;

        ConfigManager config = plugin.getConfigManager();
        LegacyComponentSerializer serializer = LegacyComponentSerializer.legacyAmpersand();


        StoreCommand.chatCooldown.put(player.getUniqueId(), System.currentTimeMillis() + 5000);


        String discordUrl = config.getDiscordURL();
        if (!discordUrl.startsWith("http")) discordUrl = "https://" + discordUrl;


        Component discordLink = Component.text(config.getDiscordURL())
                .color(NamedTextColor.AQUA)
                .decoration(TextDecoration.UNDERLINED, true)
                .clickEvent(ClickEvent.openUrl(discordUrl))
                .hoverEvent(HoverEvent.showText(Component.text("§bCliquez pour rejoindre le Discord !")));

        Component clickableMessage = Component.text()
                .append(Component.text("Rejoignez notre Discord : ", NamedTextColor.BLUE, TextDecoration.BOLD))
                .append(discordLink)
                .build();


        Component line = Component.text("§7§m--------------------------------------");
        Component cooldownMsg = serializer.deserialize(config.getLinkCooldownMessage());
        Component vide = Component.text("                              ");



        player.sendMessage(line);
        player.sendMessage(vide);
        player.sendMessage(clickableMessage);
        player.sendMessage(vide);
        player.sendMessage(line);

        return true;
    }
}