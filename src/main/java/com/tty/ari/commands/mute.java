package com.tty.ari.commands;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.sub.mute.MuteAdd;
import com.tty.ari.commands.sub.mute.MuteList;
import com.tty.ari.commands.sub.mute.MuteRemove;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "mute", permission = "ari.command.mute", tokenLength = 2, allowConsole = true)
@LiteralCommand
public class mute extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(
                new MuteAdd(),
                new MuteRemove(),
                new MuteList()
        );
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}