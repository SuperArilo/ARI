package com.tty.ari.commands;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.sub.rank.RankMoney;
import com.tty.ari.commands.sub.rank.RankPlaytime;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "rank", permission = "ari.command.rank", tokenLength = 2, allowConsole = true)
@LiteralCommand
public class rank extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new RankPlaytime(), new RankMoney());
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
