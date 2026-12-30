package com.tty.ari.commands.sub.rank;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.args.rank.RankMoneyArgs;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "money", permission = "ari.command.rank.money", tokenLength = 2, allowConsole = true)
@LiteralCommand
public class RankMoney extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new RankMoneyArgs(this));
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}