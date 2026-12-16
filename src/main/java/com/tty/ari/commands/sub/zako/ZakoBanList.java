package com.tty.ari.commands.sub.zako;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.args.zako.ZakoBanListArgs;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "banlist", permission = "ari.command.zako.banlist", tokenLength = 2, allowConsole = true)
@LiteralCommand
public class ZakoBanList extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new ZakoBanListArgs(this));
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}