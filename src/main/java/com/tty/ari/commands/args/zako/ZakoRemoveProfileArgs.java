package com.tty.ari.commands.args.zako;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.RequiredArgumentCommand;
import com.tty.ari.entity.ServerHome;
import com.tty.ari.entity.ServerPlayer;
import com.tty.ari.entity.WhitelistInstance;
import com.tty.ari.tool.PlayerCache;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "name | uuid (string)", permission = "ari.command.zako.removeprofile", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class ZakoRemoveProfileArgs extends RequiredArgumentCommand<String> {

    @Override
    protected @NotNull ArgumentType<String> argumentType() {
        return StringArgumentType.string();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        return null;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(args[2]);

        if (offlinePlayer == null) {
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-player.not-exist")));
            return;
        }

        UUID uuid = offlinePlayer.getUniqueId();

        if (offlinePlayer instanceof Player player && player.isOnline()) {
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-player.fail-by-player-online")));
            return;
        }

        CompletableFuture<Integer> f1 = Ari.REPOSITORY_MANAGER.players().delete(Query.of(ServerPlayer.class).eq(ServerPlayer::getPlayerUUID, uuid.toString()));
        CompletableFuture<Integer> f2 = Ari.REPOSITORY_MANAGER.homes().forOwner(uuid.toString()).delete(Query.of(ServerHome.class));
        CompletableFuture<Integer> f3 = Ari.REPOSITORY_MANAGER.whitelist().delete(Query.of(WhitelistInstance.class).eq(WhitelistInstance::getPlayerUUID, uuid.toString()));

        try {
            CompletableFuture.allOf(f1, f2, f3).join();
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.command.execute-success")));
        } catch (Exception e) {
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-error")));
            Ari.instance.getLog().error(e);
        }

    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
