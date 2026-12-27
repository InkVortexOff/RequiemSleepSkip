package com.requiem.sleepskip;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SleepCommand implements CommandExecutor {

    private final RequiemSleepSkip plugin;
    private final VoteManager voteManager;

    public SleepCommand(RequiemSleepSkip plugin, VoteManager voteManager) {
        this.plugin = plugin;
        this.voteManager = voteManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cТолько игроки могут использовать эту команду!");
            return true;
        }

        voteManager.vote(player);
        return true;
    }
}
