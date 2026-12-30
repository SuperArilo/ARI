package com.tty.ari.commands;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.tool.ConfigUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

@CommandMeta(displayName = "bal", permission = "ari.command.bal", tokenLength = 1)
@LiteralCommand(directExecute = true)
public class bal extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) return;
        if (Ari.ECONOMY_SERVICE.isNull()) {
            ConfigUtils.t("server.message.no-economy", player).thenAccept(player::sendMessage);
            return;
        }
        ConfigUtils.t("function.economy.balance", player).thenAccept(player::sendMessage);
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}