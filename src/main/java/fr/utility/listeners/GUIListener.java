package fr.utility.listeners;

import fr.utility.UtilityPlugin;
import fr.utility.commands.StoreCommand;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jetbrains.annotations.NotNull;

public class GUIListener implements Listener {

    private final UtilityPlugin plugin;
    private final LegacyComponentSerializer legacySerializer = LegacyComponentSerializer.legacyAmpersand();
    private final PlainTextComponentSerializer plainSerializer = PlainTextComponentSerializer.plainText();

    public GUIListener(UtilityPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(@NotNull InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (event.getCurrentItem() == null || event.getCurrentItem().getType() == Material.AIR) return;

        String title = plainSerializer.serialize(event.getView().title()).toUpperCase();
        Material material = event.getCurrentItem().getType();

        // chck si c mes gui
        if (title.contains("BOUTIQUE") || title.contains("SOUTIENS") ||
                title.contains("MEDIA") || title.contains("RÈGLES") ||
                title.contains("RULES") || title.contains("STORE")) {

            event.setCancelled(true); // bloque interaction

            player.getScheduler().run(plugin, (task) -> {
                player.closeInventory();


                if (material == Material.COMPASS) {
                    player.performCommand("discord");

                } else if (material == Material.EMERALD) {
                    player.performCommand("store");
                } else if (material == Material.TOTEM_OF_UNDYING) {
                    player.performCommand("discord");
                }
            }, null);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerChat(@NotNull AsyncChatEvent event) {
        Player player = event.getPlayer();
        long currentTime = System.currentTimeMillis();

        if (StoreCommand.chatCooldown.containsKey(player.getUniqueId())) {
            long expirationTime = StoreCommand.chatCooldown.get(player.getUniqueId());

            if (currentTime < expirationTime) {
                event.setCancelled(true);
                String alert = plugin.getConfigManager().getLinkCooldownMessage();
                player.sendMessage(legacySerializer.deserialize(alert));
            } else {
                StoreCommand.chatCooldown.remove(player.getUniqueId());
            }
        }
    }
}