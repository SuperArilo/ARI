package com.tty.ari.command;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.dto.ComponentListPage;
import com.tty.ari.Ari;
import com.tty.ari.enumType.lang.PlaceholderRank;
import com.tty.ari.tool.ConfigUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public abstract class RankRequiredArgumentPageListCommand<E> extends RequiredArgumentPageListCommand<E> {

    private static final ThreadLocal<int[]> CONTEXT = new ThreadLocal<>();

    private final String rankCommand;

    protected RankRequiredArgumentPageListCommand(LiteralArgumentCommand parent) {
        super(parent);
        CommandMeta meta = parent.getClass().getAnnotation(CommandMeta.class);
        String pkg = parent.getClass().getPackage().getName();
        String group = pkg.substring(pkg.lastIndexOf('.') + 1);
        this.rankCommand = "/" + group + " " + meta.displayName() + " ";
    }

    protected void initRankContext(int pageNum) {
        CONTEXT.set(new int[]{pageNum, 0});
    }

    protected int currentRank() {
        int[] context = CONTEXT.get();
        return context == null ? 0 : (context[0] - 1) * pageSize() + (++context[1]);
    }

    protected CompletableFuture<Component> renderRankItem(String templateKey, OfflinePlayer context, Map<String, Component> extra) {
        Map<String, Component> map = new HashMap<>(extra);
        map.put(PlaceholderRank.ITEM_RANK_UNRESOLVED.getType(), Component.text(String.valueOf(this.currentRank())));
        return ConfigUtils.t(templateKey, context, map);
    }

    @Override
    protected @NotNull ComponentListPage dataPage(long current, long total, long totalPages) {
        return Ari.DATA_SERVICE.createComponentDataPage(
                this.pageTitleComponent(),
                this.rankCommand + (current == 1 ? current : current - 1),
                this.rankCommand + (current + 1),
                (int) current,
                (int) totalPages,
                (int) total);
    }

}