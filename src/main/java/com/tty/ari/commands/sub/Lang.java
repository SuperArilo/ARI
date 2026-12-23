package com.tty.ari.commands.sub;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.sub.lang.LangArgs;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "lang", permission = "ari.command.lang", tokenLength = 1, allowConsole = true)
@LiteralCommand
public class Lang extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new LangArgs());
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}