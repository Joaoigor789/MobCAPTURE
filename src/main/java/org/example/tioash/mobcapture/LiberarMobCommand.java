package org.example.tioash.mobcapture;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.example.tioash.mobcapture.MobCaptureManager;

public class LiberarMobCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cApenas jogadores podem usar este comando!");
            return true;
        }
        Player player = (Player) sender;
        MobCaptureManager.liberarMob(player);
        return true;
    }
}
