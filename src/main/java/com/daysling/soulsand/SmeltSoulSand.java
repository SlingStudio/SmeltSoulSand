package com.daysling.soulsand;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.FurnaceRecipe;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class SmeltSoulSand extends JavaPlugin implements CommandExecutor, TabCompleter {

    private NamespacedKey soulSandRecipeKey;
    private boolean enabled;
    private float experience;
    private int cookingTime;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfig();
        soulSandRecipeKey = new NamespacedKey(this, "soul_sand_to_sand");
        getCommand("soulsandsmelting").setExecutor(this);
        getCommand("soulsandsmelting").setTabCompleter(this);
        if (enabled) {
            getServer().addRecipe(buildRecipe());
        }
    }

    @Override
    public void onDisable() {
        if (soulSandRecipeKey != null) {
            getServer().removeRecipe(soulSandRecipeKey);
        }
    }

    private void loadConfig() {
        FileConfiguration config = getConfig();
        enabled = config.getBoolean("enabled", true);
        experience = (float) config.getDouble("experience", 2.0);
        cookingTime = config.getInt("cooking-time", 200);
    }

    private FurnaceRecipe buildRecipe() {
        ItemStack result = new ItemStack(Material.SAND);
        RecipeChoice.MaterialChoice input = new RecipeChoice.MaterialChoice(Material.SOUL_SAND);
        return new FurnaceRecipe(soulSandRecipeKey, result, input, experience, cookingTime);
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length < 1) {
            return false;
        }

        switch (args[0].toLowerCase()) {
            case "enable":
                if (enabled) {
                    sender.sendMessage("§aSoul sand smelting is already enabled.");
                    return true;
                }
                enabled = true;
                getConfig().set("enabled", true);
                saveConfig();
                getServer().addRecipe(buildRecipe());
                sender.sendMessage("§aSoul sand smelting has been enabled.");
                return true;

            case "disable":
                if (!enabled) {
                    sender.sendMessage("§cSoul sand smelting is already disabled.");
                    return true;
                }
                enabled = false;
                getConfig().set("enabled", false);
                saveConfig();
                getServer().removeRecipe(soulSandRecipeKey);
                sender.sendMessage("§cSoul sand smelting has been disabled.");
                return true;

            case "reload":
                getServer().removeRecipe(soulSandRecipeKey);
                reloadConfig();
                loadConfig();
                if (enabled) {
                    getServer().addRecipe(buildRecipe());
                }
                sender.sendMessage("§aConfiguration reloaded.");
                return true;

            default:
                return false;
        }
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>(3);
            completions.add("enable");
            completions.add("disable");
            completions.add("reload");
            return completions;
        }
        return List.of();
    }
}
