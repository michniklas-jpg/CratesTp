package de.cratestp;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class CratesTP extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("CratesTP wurde aktiviert.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("setcrates")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("Dieser Befehl kann nur im Spiel verwendet werden.");
                return true;
            }

            if (!player.hasPermission("cratestp.set")) {
                player.sendMessage("§cDafür hast du keine Berechtigung.");
                return true;
            }

            Location loc = player.getLocation();
            getConfig().set("crates.world", loc.getWorld().getName());
            getConfig().set("crates.x", loc.getX());
            getConfig().set("crates.y", loc.getY());
            getConfig().set("crates.z", loc.getZ());
            getConfig().set("crates.yaw", loc.getYaw());
            getConfig().set("crates.pitch", loc.getPitch());
            saveConfig();

            player.sendMessage("§aCrates-Position wurde gespeichert!");
            return true;
        }

        if (command.getName().equalsIgnoreCase("tptocrates")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("Dieser Befehl kann nur im Spiel verwendet werden.");
                return true;
            }

            if (!getConfig().contains("crates.world")) {
                player.sendMessage("§cDie Crates-Position wurde noch nicht gesetzt. Bitte einen Admin um /setcrates bitten.");
                return true;
            }

            String worldName = getConfig().getString("crates.world");
            World world = Bukkit.getWorld(worldName);
            if (world == null) {
                player.sendMessage("§cDie gespeicherte Crates-Welt ist gerade nicht verfügbar.");
                return true;
            }

            Location target = new Location(
                world,
                getConfig().getDouble("crates.x"),
                getConfig().getDouble("crates.y"),
                getConfig().getDouble("crates.z"),
                (float) getConfig().getDouble("crates.yaw"),
                (float) getConfig().getDouble("crates.pitch")
            );

            player.teleportAsync(target).thenAccept(success -> {
                if (success) {
                    player.sendMessage("§aDu wurdest zu den Crates teleportiert!");
                } else {
                    player.sendMessage("§cTeleportieren ist fehlgeschlagen.");
                }
            });
            return true;
        }

        return false;
    }
}
