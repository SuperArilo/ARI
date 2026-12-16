package com.tty.ari.command;

import com.tty.api.command.BaseLiteralArgumentCommand;
import com.tty.ari.Ari;
import com.tty.api.annotations.command.InfoMessages;
import org.bukkit.command.CommandSender;

@InfoMessages(base = CommandInfoMessages.class)
public abstract class LiteralArgumentCommand extends BaseLiteralArgumentCommand {

    protected LiteralArgumentCommand() {
        super(Ari.instance);
    }

    @Override
    protected boolean havePermission(CommandSender sender, String permission) {
        return Ari.PERMISSION_SERVICE.hasPermission(sender, permission);
    }

}
