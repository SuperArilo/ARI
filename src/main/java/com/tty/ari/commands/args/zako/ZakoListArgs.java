package com.tty.ari.commands.args.zako;

import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.dto.PageResult;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.command.RequiredArgumentPageListCommand;
import com.tty.ari.entity.WhitelistInstance;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.OfflinePlayer;
import org.jspecify.annotations.NonNull;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "page (int)", permission = "ari.command.zako.list", tokenLength = 3, allowConsole = true)
@ArgumentCommand
public class ZakoListArgs extends RequiredArgumentPageListCommand<WhitelistInstance> {

    private final String suggestCommand;

    public ZakoListArgs(LiteralArgumentCommand parent) {
        super(parent);
        this.suggestCommand = "/" + this.getPlugin().getName() + " zako info ";
    }

    @Override
    protected @NonNull CompletableFuture<PageResult<WhitelistInstance>> getData(int pageNum, int pageSize) {
        return Ari.REPOSITORY_MANAGER.whitelist().findPage(Query.of(WhitelistInstance.class).orderByDesc(WhitelistInstance::getAddTime), pageNum, pageSize);
    }

    @Override
    protected Component pageTitleComponent() {
        return ConfigUtils.tAfter("function.zako.page-title.whitelist");
    }

    @Override
    protected @NonNull CompletableFuture<Component> renderPageItem(WhitelistInstance entity) {
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(entity.getPlayerUUID()));
        return ConfigUtils.tList("server.player.zako.list-show.whitelist", offlinePlayer).thenCombine(ConfigUtils.t("server.player.zako.unable-record", offlinePlayer), (e, i) -> {
            Component t = e;
            if (offlinePlayer.getName() == null) {
                t = t.appendNewline().append(i);
            }
            return t.clickEvent(ClickEvent.runCommand(this.suggestCommand + entity.getPlayerUUID()));
        });
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
