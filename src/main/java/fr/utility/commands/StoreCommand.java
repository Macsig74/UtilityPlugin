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

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class StoreCommand implements CommandExecutor {

    private final UtilityPlugin plugin;


    public static final Map<UUID, Long> chatCooldown = new ConcurrentHashMap<>();

    public StoreCommand(UtilityPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;

        ConfigManager config = plugin.getConfigManager();
        LegacyComponentSerializer serializer = LegacyComponentSerializer.legacyAmpersand();

        // COOOOOOOOOOLLDOWN
        chatCooldown.put(player.getUniqueId(), System.currentTimeMillis() + 5000);

        // URLLLLL
        String storeUrl = "https://store.aotsmp.net";

        Component storeLink = Component.text("store.aotsmp.net")
                .color(NamedTextColor.YELLOW) // Jaune pour ressortir sur l'orange
                .decoration(TextDecoration.UNDERLINED, true)
                .clickEvent(ClickEvent.openUrl(storeUrl))
                .hoverEvent(HoverEvent.showText(Component.text("§6Cliquez pour voir nos grades et cosmétiques !")));

        Component clickableStore = Component.text()
                .append(Component.text("Boutique officielle : ", NamedTextColor.GOLD, TextDecoration.BOLD)) // GOLD = Orange Minecraft
                .append(storeLink)
                .build();


        Component separator = Component.text("§7§m--------------------------------------");
        Component cooldownMsg = serializer.deserialize(config.getLinkCooldownMessage());
        Component vide = Component.text("                              ");

        // envoi
        player.sendMessage(separator);
        player.sendMessage(vide);
        player.sendMessage(clickableStore);
        player.sendMessage(vide);
        player.sendMessage(separator);

        return true;
    }
}