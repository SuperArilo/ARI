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
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "page (int)", permission = "ari.command.rank.money", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class RankMoneyArgs extends RankRequiredArgumentPageListCommand<ServerPlayer> {

    public RankMoneyArgs(LiteralArgumentCommand parent) {
        super(parent);
    }

    @Override
    protected CompletableFuture<PageResult<ServerPlayer>> getData(int pageNum, int pageSize) {
        return Ari.REPOSITORY_MANAGER.players()
                .findAll(Query.of(ServerPlayer.class))
                .thenApply(all -> {
                    List<Map.Entry<ServerPlayer, Double>> entries = new ArrayList<>();
                    for (ServerPlayer entity : all) {
                        double balance = this.balanceOf(entity);
                        if (balance > 0) {
                            entries.add(Map.entry(entity, balance));
                        }
                    }
                    entries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
                    long total = entries.size();
                    long totalPages = total == 0 ? 0 : (total + pageSize - 1) / pageSize;
                    List<ServerPlayer> records = entries.stream()
                            .skip((long) (pageNum - 1) * pageSize)
                            .limit(pageSize)
                            .map(Map.Entry::getKey)
                            .toList();
                    this.initRankContext(pageNum);
                    return PageResult.build(records, total, totalPages, pageNum);
                });
    }

    @Override
    protected Component pageTitleComponent() {
        return ConfigUtils.tAfter("function.rank.money-page-title");
    }

    @Override
    protected CompletableFuture<Component> renderPageItem(ServerPlayer entity) {
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(entity.getPlayerUUID()));
        return this.renderRankItem("server.player.rank.money-list-show", offlinePlayer, Map.of());
    }

    private double balanceOf(ServerPlayer entity) {
        UUID uuid = UUID.fromString(entity.getPlayerUUID());
        Player online = Bukkit.getPlayer(uuid);
        return online != null
                ? Ari.ECONOMY_SERVICE.getBalance(online)
                : Ari.ECONOMY_SERVICE.getBalance(Bukkit.getOfflinePlayer(uuid));
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}