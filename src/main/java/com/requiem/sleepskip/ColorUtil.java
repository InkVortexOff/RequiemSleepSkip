package com.requiem.sleepskip;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ColorUtil {

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([0-9a-fA-F]{6})");

    public static Component colorize(String text) {
        if (text == null) return Component.empty();

        Matcher matcher = HEX_PATTERN.matcher(text);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            String hex = matcher.group(1);
            String replacement = "§x"
                    + "§" + hex.charAt(0)
                    + "§" + hex.charAt(1)
                    + "§" + hex.charAt(2)
                    + "§" + hex.charAt(3)
                    + "§" + hex.charAt(4)
                    + "§" + hex.charAt(5);
            matcher.appendReplacement(sb, replacement);
        }
        matcher.appendTail(sb);
        text = sb.toString();

        text = text.replace("&0", "§0").replace("&1", "§1").replace("&2", "§2")
                   .replace("&3", "§3").replace("&4", "§4").replace("&5", "§5")
                   .replace("&6", "§6").replace("&7", "§7").replace("&8", "§8")
                   .replace("&9", "§9").replace("&a", "§a").replace("&b", "§b")
                   .replace("&c", "§c").replace("&d", "§d").replace("&e", "§e")
                   .replace("&f", "§f").replace("&k", "§k").replace("&l", "§l")
                   .replace("&m", "§m").replace("&n", "§n").replace("&o", "§o")
                   .replace("&r", "§r");

        LegacyComponentSerializer serializer = LegacyComponentSerializer.builder()
                .hexCharacter('§')
                .build();

        return serializer.deserialize(text);
    }

    public static Component legacy(String text) {
        if (text == null) return Component.empty();
        return LegacyComponentSerializer.legacySection().deserialize(text);
    }
}
