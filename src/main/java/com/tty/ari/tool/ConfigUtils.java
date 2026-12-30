package com.tty.ari.tool;

import com.tty.ari.Ari;
import com.tty.ari.configuration.lang.LangConfig;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ConfigUtils {

    public static CompletableFuture<Component> t(String key, Player player) {
        return Ari.instance.getEngine().render(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key), player);
    }

    public static CompletableFuture<Component> t(String key, OfflinePlayer offlinePlayer) {
        return Ari.instance.getEngine().render(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key), offlinePlayer);
    }

    public static CompletableFuture<Component> t(String key, Player player, Map<String, Component> map) {
        return Ari.instance.getEngine().render(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key), player, map);
    }

    public static CompletableFuture<Component> t(String key, OfflinePlayer offlinePlayer, Map<String, Component> map) {
        return Ari.instance.getEngine().render(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key), offlinePlayer, map);
    }

    public static CompletableFuture<Component> tList(String key, OfflinePlayer offlinePlayer) {
        return Ari.instance.getEngine().renderList(Ari.instance.getConfigurationManager().get(LangConfig.class).getStringList(key), offlinePlayer);
    }

    public static CompletableFuture<Component> tList(String key) {
        return Ari.instance.getEngine().renderList(Ari.instance.getConfigurationManager().get(LangConfig.class).getStringList(key), null);
    }

    public static CompletableFuture<List<Component>> tAsList(String key) {
        return Ari.instance.getEngine().renderAsComponentList(Ari.instance.getConfigurationManager().get(LangConfig.class).getStringList(key), null);
    }

    public static CompletableFuture<List<Component>> tAsList(String key, Player player) {
        return Ari.instance.getEngine().renderAsComponentList(Ari.instance.getConfigurationManager().get(LangConfig.class).getStringList(key), player);
    }

    public static CompletableFuture<List<Component>> tAsList(String key, OfflinePlayer offlinePlayer) {
        return Ari.instance.getEngine().renderAsComponentList(Ari.instance.getConfigurationManager().get(LangConfig.class).getStringList(key), offlinePlayer);
    }

    public static CompletableFuture<Component> t(String key) {
        return Ari.instance.getEngine().render(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key), null);
    }

    public static Component tAfter(String key, Map<String, Component> map) {
        return Ari.instance.getEngine().directRender(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key), map);
    }

    public static Component tAfter(String key) {
        return Ari.instance.getEngine().directRender(Ari.instance.getConfigurationManager().get(LangConfig.class).getString(key));
    }

    /**
     * 从 arilib lang 读取时长单位（顺序：天、小时、分钟、秒），键缺失时回退中文默认
     */
    public static String[] timeUnits() {
        return new String[]{
                unitOrDefault("base.time.unit-day", "天"),
                unitOrDefault("base.time.unit-hour", "小时"),
                unitOrDefault("base.time.unit-minute", "分钟"),
                unitOrDefault("base.time.unit-second", "秒")
        };
    }

    private static String unitOrDefault(String key, String def) {
        String value = Ari.DATA_SERVICE.getValue(key);
        return (value == null || value.isEmpty()) ? def : value;
    }

}
