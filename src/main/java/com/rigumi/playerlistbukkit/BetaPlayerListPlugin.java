package com.rigumi.playerlistbukkit;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.Event.Priority;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BetaPlayerListPlugin extends JavaPlugin {
    // A chat line the client mod can recognize and hide.
    public static final String PREFIX = "[BPL] ";

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvent(Event.Type.PLAYER_COMMAND_PREPROCESS, new PlayerListener() {
            @Override
            public void onPlayerCommandPreprocess(PlayerCommandPreprocessEvent event) {
                handleCommand(event);
            }
        }, Priority.Normal, this);

        System.out.println("[BetaPlayerList] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[BetaPlayerList] Disabled");
    }

    private void handleCommand(PlayerCommandPreprocessEvent event) {
        if (event == null || event.isCancelled()) return;
        String msg = event.getMessage();
        if (msg == null) return;
        msg = msg.trim();
        if (!msg.equalsIgnoreCase("/list") && !msg.toLowerCase().startsWith("/list ")) return;

        Player p = event.getPlayer();
        if (p == null) return;

        List<String> names = new ArrayList<String>();
        Player[] online = getServer().getOnlinePlayers();
        for (int i = 0; i < online.length; i++) {
            Player op = online[i];
            if (op != null && op.getName() != null) {
                names.add(op.getName());
            }
        }
        Collections.sort(names, String.CASE_INSENSITIVE_ORDER);

        StringBuilder sb = new StringBuilder();
        sb.append(PREFIX).append("Players(").append(names.size()).append("): ");
        for (int i = 0; i < names.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(names.get(i));
        }

        p.sendMessage(sb.toString());
        event.setCancelled(true); // prevent duplicate vanilla/bukkit output; modded clients hide this line anyway
    }
}
