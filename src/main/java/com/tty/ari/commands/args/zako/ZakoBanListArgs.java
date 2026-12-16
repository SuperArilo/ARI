package com.tty.ari.commands.args.zako;

import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.dto.PageResult;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.command.RequiredArgumentPageListCommand;
import com.tty.ari.entity.BanPlayer;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.jspecify.annotations.NonNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "page (int)", permission = "ari.command.zako.banlist", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class ZakoBanListArgs extends RequiredArgumentPageListCommand<BanPlayer> {

    public ZakoBanListArgs(LiteralArgumentCommand parent) {
        super(parent);
    }

    @Override
    protected @NonNull CompletableFuture<PageResult<BanPlayer>> getData(int pageNum, int pageSize) {
        return Ari.REPOSITORY_MANAGER.bans().findPage(Query.of(BanPlayer.class).orderByDesc(BanPlayer::getId), pageNum, pageSize);
    }

    @Override
    protected Component pageTitleComponent() {
        return ConfigUtils.tAfter("function.zako.page-title.ban");
    }

    @Override
    protected @NonNull CompletableFuture<Component> renderPageItem(BanPlayer entity) {
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(entity.getPlayerUUID()));
        return ConfigUtils.tList("server.player.zako.list-show.ban", offlinePlayer).thenCombine(ConfigUtils.t("server.player.zako.unable-record", offlinePlayer), (e, i) -> {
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
