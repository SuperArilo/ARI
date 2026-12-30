package com.tty.ari.commands.sub.debug;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.persistence.CachedRepository;
import com.tty.api.persistence.model.EntityModel;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.enumType.lang.PlaceholderDebug;
import com.tty.ari.tool.ConfigUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@CommandMeta(displayName = "cache", permission = "ari.command.debug", tokenLength = 2, allowConsole = true)
@LiteralCommand(directExecute = true)
public class Cache extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new Clear(), new CacheEntity());
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        Collection<CachedRepository<?, ?>> repositories = Ari.REPOSITORY_MANAGER.repositories();

        sender.sendMessage(ConfigUtils.tAfter("function.debug.cache.header", Map.of(PlaceholderDebug.COUNT_UNRESOLVED.getType(), Component.text(String.valueOf(repositories.size())))));

        int total = 0;
        for (CachedRepository<?, ?> repository : repositories) {

            EntityModel<?, ?> model = repository.model();
            int singles = repository.cachedSingleCount();
            int collections = repository.cachedCollectionCount();
            total += repository.cachedQueryCount();

            String scope = model.grouped() ? "grouped=" + model.ownerProperty() : "shared";
            sender.sendMessage(ConfigUtils.tAfter("function.debug.cache.entry",
                    Map.of(
                            PlaceholderDebug.ENTITY_UNRESOLVED.getType(), Component.text(model.entityType().getSimpleName()),
                            PlaceholderDebug.SCOPE_UNRESOLVED.getType(), Component.text(scope),
                            PlaceholderDebug.ID_UNRESOLVED.getType(), Component.text(model.idProperty()),
                            PlaceholderDebug.SINGLES_UNRESOLVED.getType(), Component.text(String.valueOf(singles)),
                            PlaceholderDebug.COLLECTIONS_UNRESOLVED.getType(), Component.text(String.valueOf(collections))
                    )
            ));
        }
        sender.sendMessage(ConfigUtils.tAfter("function.debug.cache.total", Map.of(PlaceholderDebug.COUNT_UNRESOLVED.getType(), Component.text(String.valueOf(total)))));
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
