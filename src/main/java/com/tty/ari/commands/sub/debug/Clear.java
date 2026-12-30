package com.tty.ari.commands.sub.debug;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.persistence.CachedRepository;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.enumType.lang.PlaceholderDebug;
import com.tty.ari.tool.ConfigUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@CommandMeta(displayName = "clear", permission = "ari.command.debug", tokenLength = 3, allowConsole = true)
@LiteralCommand(directExecute = true)
public class Clear extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        Collection<CachedRepository<?, ?>> repositories = Ari.REPOSITORY_MANAGER.repositories();
        int count = 0;
        for (CachedRepository<?, ?> repository : repositories) {
            repository.clearCache();
            count++;
        }
        sender.sendMessage(ConfigUtils.tAfter("function.debug.cache.cleared", Map.of(PlaceholderDebug.COUNT_UNRESOLVED.getType(), Component.text(String.valueOf(count)))));
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
