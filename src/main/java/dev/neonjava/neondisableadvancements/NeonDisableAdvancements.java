package dev.neonjava.neondisableadvancements;

import org.bukkit.Bukkit;
import org.bukkit.GameRule;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.util.Objects;

public class NeonDisableAdvancements extends JavaPlugin implements Listener, CommandExecutor {
    private boolean disableAdvancements;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfigValues();

        getServer().getPluginManager().registerEvents(this, this);
        Objects.requireNonNull(getCommand("neondisableadvancements")).setExecutor(this);

        applyGameRuleToAllWorlds();

        getLogger().info("NeonDisableAdvancements enabled successfully!");
    }

    public void loadConfigValues() {
        reloadConfig();
        disableAdvancements = getConfig().getBoolean("disable-advancements", true);
    }

    private void applyGameRuleToAllWorlds() {
        if (disableAdvancements) {
            for (World world : Bukkit.getWorlds()) {
                world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false);
                getLogger().info("Disabled advancement announcements for world: " + world.getName());
            }
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("neondisableadvancements.admin")) {
                sender.sendMessage(MiniMessage.miniMessage().deserialize("<red>You do not have permission to run this command.</red>"));
                return true;
            }
            loadConfigValues();
            applyGameRuleToAllWorlds();
            sender.sendMessage(MiniMessage.miniMessage().deserialize("<green>NeonDisableAdvancements configuration reloaded and applied!</green>"));
            return true;
        }
        sender.sendMessage(MiniMessage.miniMessage().deserialize("<yellow>Usage: /neondisableadvancements reload</yellow>"));
        return true;
    }

    @EventHandler
    public void onWorldLoad(WorldLoadEvent event) {
        if (disableAdvancements) {
            World world = event.getWorld();
            world.setGameRule(GameRule.ANNOUNCE_ADVANCEMENTS, false);
            getLogger().info("Automatically disabled advancement announcements for newly loaded world: " + world.getName());
        }
    }
}
