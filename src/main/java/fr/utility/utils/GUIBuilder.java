package fr.utility.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class GUIBuilder {

    private static final LegacyComponentSerializer SERIALIZER = LegacyComponentSerializer.legacyAmpersand();

    /**
     * Crée un gui simple
     */
    public static Inventory createGUI(String title, String itemName, String itemLore, String materialName) {

        Component guiTitle = SERIALIZER.deserialize(title);
        Inventory inv = Bukkit.createInventory(null, 27, guiTitle);

        Material material = Material.matchMaterial(materialName.toUpperCase());
        if (material == null) material = Material.BARRIER; // Repli si le nom est faux


        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta != null) {

            meta.displayName(SERIALIZER.deserialize(itemName));


            List<Component> lore = new ArrayList<>();

            for (String line : itemLore.split("\n")) {
                lore.add(SERIALIZER.deserialize(line));
            }
            meta.lore(lore);

            item.setItemMeta(meta);
        }


        inv.setItem(13, item);

        return inv;
    }
}