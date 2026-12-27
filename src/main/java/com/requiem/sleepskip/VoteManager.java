package com.requiem.sleepskip;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class VoteManager {

    private final RequiemSleepSkip plugin;
    private final Set<UUID> voters = new HashSet<>();
    private BukkitTask skipTask;
    private BukkitTask actionBarTask;
    private boolean skipping = false;

    public VoteManager(RequiemSleepSkip plugin) {
        this.plugin = plugin;
    }

    public void vote(Player player) {
        if (skipping) {
            player.sendMessage(ColorUtil.colorize("&cНочь уже пропускается!"));
            return;
        }

        if (!isNight()) {
            player.sendMessage(ColorUtil.colorize("&cГолосование доступно только ночью!"));
            return;
        }

        if (voters.contains(player.getUniqueId())) {
            player.sendMessage(ColorUtil.colorize("&cВы уже голосовали!"));
            return;
        }

        voters.add(player.getUniqueId());

        int required = getRequiredVotes();
        int current = voters.size();

        String msg = plugin.getConfig().getString("message-vote",
                "&#ffd700%player% &7проголосовал за ночь. &#ffd700[%current%/%required%]");
        msg = msg.replace("%player%", player.getName())
                 .replace("%current%", String.valueOf(current))
                 .replace("%required%", String.valueOf(required));

        broadcast(msg);
        sendActionBar(msg);

        if (current >= required) {
            startSkip();
        }
    }

    private boolean isNight() {
        World world = Bukkit.getWorlds().get(0);
        if (world == null) return false;
        long time = world.getTime();
        return time >= 13000 && time < 24000;
    }

    private int getRequiredVotes() {
        FileConfiguration config = plugin.getConfig();
        String mode = config.getString("mode", "percent");

        if ("amount".equalsIgnoreCase(mode)) {
            return config.getInt("amount", 10);
        } else {
            double percent = config.getDouble("percent", 10.0);
            int online = Bukkit.getOnlinePlayers().size();
            int required = (int) Math.ceil(online * percent / 100.0);
            return Math.max(1, required);
        }
    }

    private void startSkip() {
        skipping = true;

        String startMsg = plugin.getConfig().getString("message-start",
                "&#00ff00Достаточно голосов! Ночь ускоряется...");
        broadcast(startMsg);

        FileConfiguration config = plugin.getConfig();
        int skipSeconds = config.getInt("skip-seconds", 20);

        World world = Bukkit.getWorlds().get(0);
        if (world == null) {
            resetVote();
            return;
        }

        long currentTime = world.getTime();
        long ticksToEnd = 24000 - currentTime;

        if (ticksToEnd <= 0) {
            world.setTime(0);
            resetVote();
            return;
        }

        long startTicks = currentTime;
        double ticksPerTick = (double) ticksToEnd / (skipSeconds * 20.0);

        skipTask = new BukkitRunnable() {
            private double accumulated = 0;

            @Override
            public void run() {
                if (world.getTime() >= 24000 || world.getTime() < 13000) {
                    world.setTime(0);
                    String doneMsg = plugin.getConfig().getString("message-done",
                            "&#00ff00Ночь пропущена!");
                    broadcast(doneMsg);
                    stopActionBar();
                    resetVote();
                    this.cancel();
                    return;
                }

                accumulated += ticksPerTick;
                long add = (long) accumulated;
                if (add > 0) {
                    world.setTime(world.getTime() + add);
                    accumulated -= add;
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);

        startActionBar(startTicks);
    }

    private void startActionBar(long startTicks) {
        actionBarTask = new BukkitRunnable() {
            @Override
            public void run() {
                World world = Bukkit.getWorlds().get(0);
                if (world == null) return;

                long current = world.getTime();
                long total = 24000 - startTicks;
                long elapsed = current - startTicks;
                if (elapsed < 0) elapsed = 0;

                int percent = (int) Math.min(100, (elapsed * 100) / total);

                String barTemplate = plugin.getConfig().getString("message-actionbar",
                        "&#ffd700Ночь пропускается... &#00ff00%percent%%%");
                String bar = barTemplate.replace("%percent%", String.valueOf(percent));

                sendActionBar(bar);
            }
        }.runTaskTimer(plugin, 5L, 5L);
    }

    private void stopActionBar() {
        if (actionBarTask != null && !actionBarTask.isCancelled()) {
            actionBarTask.cancel();
        }
    }

    public void cancelSkip() {
        if (skipTask != null && !skipTask.isCancelled()) {
            skipTask.cancel();
        }
        stopActionBar();
        resetVote();
    }

    private void resetVote() {
        voters.clear();
        skipping = false;
    }

    private void broadcast(String raw) {
        Component prefix = ColorUtil.colorize("&8[&6Сон&8] ");
        Component component = ColorUtil.colorize(raw);
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendMessage(prefix.append(component));
        }
    }

    private void sendActionBar(String raw) {
        Component component = ColorUtil.colorize(raw);
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendActionBar(component);
        }
    }

    public int getVoteCount() {
        return voters.size();
    }

    public boolean hasVoted(Player player) {
        return voters.contains(player.getUniqueId());
    }

    public boolean isSkipping() {
        return skipping;
    }
}
