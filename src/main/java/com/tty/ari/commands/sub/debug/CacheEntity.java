package com.tty.ari.commands.sub.debug;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.persistence.CachedRepository;
import com.tty.api.persistence.model.EntityModel;
import com.tty.api.utils.PublicFunctionUtils;
import com.tty.ari.Ari;
import com.tty.ari.command.RequiredArgumentCommand;
import com.tty.ari.enumType.lang.PlaceholderDebug;
import com.tty.ari.tool.ConfigUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "entity", permission = "ari.command.debug", tokenLength = 3, allowConsole = true)
@ArgumentCommand(isSuggests = true)
public class CacheEntity extends RequiredArgumentCommand<String> {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    protected @NotNull ArgumentType<String> argumentType() {
        return StringArgumentType.word();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        Set<String> names = new HashSet<>();
        for (CachedRepository<?, ?> repository : Ari.REPOSITORY_MANAGER.repositories())
            names.add(repository.model().entityType().getSimpleName());
        return CompletableFuture.completedFuture(PublicFunctionUtils.tabList(args.length > 2 ? args[2] : "", names));
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        String target = args[2];
        for (CachedRepository<?, ?> repository : Ari.REPOSITORY_MANAGER.repositories()) {
            EntityModel<?, ?> model = repository.model();
            if (!model.entityType().getSimpleName().equalsIgnoreCase(target)) continue;
            String scope = model.grouped() ? "grouped=" + model.ownerProperty() : "shared";
            sender.sendMessage(ConfigUtils.tAfter("function.debug.cache.entry",
                    Map.of(
                            PlaceholderDebug.ENTITY_UNRESOLVED.getType(), Component.text(model.entityType().getSimpleName()),
                            PlaceholderDebug.SCOPE_UNRESOLVED.getType(), Component.text(scope),
                            PlaceholderDebug.ID_UNRESOLVED.getType(), Component.text(model.idProperty()),
                            PlaceholderDebug.SINGLES_UNRESOLVED.getType(), Component.text(String.valueOf(repository.cachedSingleCount())),
                            PlaceholderDebug.COLLECTIONS_UNRESOLVED.getType(), Component.text(String.valueOf(repository.cachedCollectionCount()))
                    )
            ));
            return;
        }
        sender.sendMessage(ConfigUtils.tAfter("function.debug.cache.unknown-entity", Map.of(PlaceholderDebug.ENTITY_UNRESOLVED.getType(), Ari.instance.getEngine().directRender(target))));
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
