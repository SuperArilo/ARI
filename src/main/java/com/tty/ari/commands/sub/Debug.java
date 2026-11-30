package com.tty.ari.commands.sub;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.sub.debug.Cache;
import com.tty.ari.commands.sub.debug.Disable;
import com.tty.ari.commands.sub.debug.Enable;
import com.tty.ari.tool.ConfigUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

@CommandMeta(displayName = "debug", permission = "ari.command.debug", tokenLength = 1, allowConsole = true)
@LiteralCommand
public class Debug extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new Enable(), new Disable(), new Cache());
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }

    public static void set(CommandSender sender, boolean enabled) {
        Ari.instance.getConfig().set("debug.enable", enabled);
        Ari.instance.saveConfig();
        Ari.instance.setDebug(enabled);

        String key = enabled ? "function.debug.enabled" : "function.debug.disabled";
        if (sender instanceof Player player) {
            ConfigUtils.t(key, player).thenAccept(sender::sendMessage);
        } else {
            ConfigUtils.t(key).thenAccept(sender::sendMessage);
        }
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
