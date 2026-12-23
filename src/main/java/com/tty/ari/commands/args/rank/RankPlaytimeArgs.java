package com.tty.ari.commands.args.rank;

import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.dto.ComponentListPage;
import com.tty.api.dto.PageResult;
import com.tty.api.persistence.query.Query;
import com.tty.api.utils.TimeFormatUtils;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.command.RequiredArgumentPageListCommand;
import com.tty.ari.entity.ServerPlayer;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "page (int)", permission = "ari.command.rank.playtime", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class RankPlaytimeArgs extends RequiredArgumentPageListCommand<ServerPlayer> {

    private static final ThreadLocal<int[]> CONTEXT = new ThreadLocal<>();

    public RankPlaytimeArgs(LiteralArgumentCommand parent) {
        super(parent);
    }

    @Override
    protected @NonNull CompletableFuture<PageResult<ServerPlayer>> getData(int pageNum, int pageSize) {
        return Ari.REPOSITORY_MANAGER.players()
                .findPage(Query.of(ServerPlayer.class)
                        .gt(ServerPlayer::getTotalOnlineTime, 0L)
                        .orderByDesc(ServerPlayer::getTotalOnlineTime),
                        pageNum, pageSize)
                .thenApply(result -> {
                    CONTEXT.set(new int[]{pageNum, 0});
                    return result;
                });
    }

    @Override
    protected Component pageTitleComponent() {
        return ConfigUtils.tAfter("function.rank.page-title");
    }

    @Override
    protected @NonNull CompletableFuture<Component> renderPageItem(ServerPlayer entity) {
        int[] context = CONTEXT.get();
        int rank = context == null ? 0 : (context[0] - 1) * pageSize() + (++context[1]);
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(entity.getPlayerUUID()));
        String name = offlinePlayer.getName() != null ? offlinePlayer.getName() : entity.getPlayerName();
        return CompletableFuture.completedFuture(ConfigUtils.tAfter("server.player.rank.list-show", Map.of(
                "rank", Component.text(String.valueOf(rank)),
                "player_name", Component.text(name),
                "online_time", Component.text(TimeFormatUtils.format(entity.getTotalOnlineTime(), ConfigUtils.timeUnits()))
        )));
    }

    @Override
    protected @NotNull ComponentListPage dataPage(long current, long total, long totalPages) {
        return Ari.DATA_SERVICE.createComponentDataPage(
                this.pageTitleComponent(),
                "/rank playtime " + (current == 1 ? current : current - 1),
                "/rank playtime " + (current + 1),
                (int) current,
                (int) totalPages,
                (int) total);
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}