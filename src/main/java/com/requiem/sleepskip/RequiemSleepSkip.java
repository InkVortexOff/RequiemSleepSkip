package com.requiem.sleepskip;

import org.bukkit.plugin.java.JavaPlugin;

public final class RequiemSleepSkip extends JavaPlugin {

    private VoteManager voteManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        voteManager = new VoteManager(this);
        getCommand("sleep").setExecutor(new SleepCommand(this, voteManager));
        getCommand("rss").setExecutor(new ReloadCommand(this));

        getLogger().info("RequiemSleepSkip включён!");
    }

    @Override
    public void onDisable() {
        if (voteManager != null) {
            voteManager.cancelSkip();
        }
        getLogger().info("RequiemSleepSkip выключён!");
    }

    public VoteManager getVoteManager() {
        return voteManager;
    }
}
