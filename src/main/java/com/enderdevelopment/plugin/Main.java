package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class Main extends JavaPlugin {

    private NamespacedKey swordKey;

    @Override
    public void onEnable() {
        swordKey = new NamespacedKey(this, "special_sword");
        getLogger().info("SwordPlugin enabled. Use /sword to get the special sword.");
    }

    @Override
    public void onDisable() {
        getLogger().info("SwordPlugin disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
            return true;
        }
        giveSword(player);
        player.sendMessage(Component.text("You received the Special Sword!", NamedTextColor.GOLD));
        return true;
    }

    private void giveSword(Player player) {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta == null) {
            return;
        }
        meta.displayName(Component.text("Special Sword", NamedTextColor.AQUA, TextDecoration.BOLD));
        meta.lore(List.of(
                Component.text("Forged in the End.", NamedTextColor.DARK_PURPLE),
                Component.text("Grants its bearer great power.", NamedTextColor.GRAY)
        ));
        meta.setUnbreakable(true);

        Enchantment sharpness = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("sharpness"));
        if (sharpness != null) {
            meta.addEnchant(sharpness, 10, true);
        }
        Enchantment fireAspect = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("fire_aspect"));
        if (fireAspect != null) {
            meta.addEnchant(fireAspect, 2, true);
        }
        Enchantment looting = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("looting"));
        if (looting != null) {
            meta.addEnchant(looting, 3, true);
        }
        Enchantment sweeping = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("sweeping_edge"));
        if (sweeping != null) {
            meta.addEnchant(sweeping, 3, true);
        }

        meta.getPersistentDataContainer().set(swordKey, org.bukkit.persistence.PersistentDataType.BYTE, (byte) 1);
        sword.setItemMeta(meta);
        player.getInventory().addItem(sword);
    }
}
