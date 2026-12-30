package com.tty.ari.commands.args.rank;

import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.dto.PageResult;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.command.RankRequiredArgumentPageListCommand;
import com.tty.ari.entity.ServerPlayer;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "page (int)", permission = "ari.command.rank.playtime", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class RankPlaytimeArgs extends RankRequiredArgumentPageListCommand<ServerPlayer> {

    public RankPlaytimeArgs(LiteralArgumentCommand parent) {
        super(parent);
    }

    @Override
    protected CompletableFuture<PageResult<ServerPlayer>> getData(int pageNum, int pageSize) {
        return Ari.REPOSITORY_MANAGER.players()
                .findPage(Query.of(ServerPlayer.class)
                        .gt(ServerPlayer::getTotalOnlineTime, 0L)
                        .orderByDesc(ServerPlayer::getTotalOnlineTime),
                        pageNum, pageSize)
                .thenApply(result -> {
                    this.initRankContext(pageNum);
                    return result;
                });
    }

    @Override
    protected Component pageTitleComponent() {
        return ConfigUtils.tAfter("function.rank.page-title");
    }

    @Override
    protected CompletableFuture<Component> renderPageItem(ServerPlayer entity) {
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(entity.getPlayerUUID()));
        return this.renderRankItem("server.player.rank.list-show", offlinePlayer, Map.of());
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}