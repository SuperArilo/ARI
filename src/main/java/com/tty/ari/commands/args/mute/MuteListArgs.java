package com.tty.ari.commands.args.mute;

import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.dto.PageResult;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.command.RequiredArgumentPageListCommand;
import com.tty.ari.entity.MutePlayer;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "page (int)", permission = "ari.command.mute.list", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class MuteListArgs extends RequiredArgumentPageListCommand<MutePlayer> {

    public MuteListArgs(LiteralArgumentCommand parent) {
        super(parent);
    }

    @Override
    protected @NonNull CompletableFuture<PageResult<MutePlayer>> getData(int pageNum, int pageSize) {
        return Ari.REPOSITORY_MANAGER.mutes()
                .findAll(Query.of(MutePlayer.class).orderByDesc(MutePlayer::getId))
                .thenApply(all -> {
                    long now = System.currentTimeMillis();
                    List<MutePlayer> active = all.stream()
                            .filter(mute -> mute.getEndTime() > now)
                            .toList();
                    int total = active.size();
                    int from = (pageNum - 1) * pageSize;
                    List<MutePlayer> records = from >= total
                            ? List.of()
                            : active.subList(from, Math.min(from + pageSize, total));
                    return PageResult.build(records, total, (total + pageSize - 1) / pageSize, pageNum);
                });
    }

    @Override
    protected Component pageTitleComponent() {
        return ConfigUtils.tAfter("function.mute.page-title");
    }

    @Override
    protected @NonNull CompletableFuture<Component> renderPageItem(MutePlayer entity) {
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(entity.getPlayerUUID()));
        return ConfigUtils.tList("server.player.mute.list-show", offlinePlayer).thenCombine(ConfigUtils.t("server.player.mute.unable-record", offlinePlayer), (e, i) -> {
            Component t = e;
            if (offlinePlayer.getName() == null) {
                t = t.appendNewline().append(i);
            }
            return t;
        });
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
