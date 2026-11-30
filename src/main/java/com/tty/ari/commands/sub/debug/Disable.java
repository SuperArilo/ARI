package com.tty.ari.commands.sub.debug;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.sub.Debug;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "disable", permission = "ari.command.debug", tokenLength = 2, allowConsole = true)
@LiteralCommand(directExecute = true)
public class Disable extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        Debug.set(sender, false);
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
