package com.tty.ari.commands.sub.mute;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.dto.ComponentListPage;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.args.mute.MuteListArgs;
import com.tty.ari.entity.MutePlayer;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "list", permission = "ari.command.mute.list", tokenLength = 2, allowConsole = true)
@LiteralCommand(directExecute = true)
public class MuteList extends LiteralArgumentCommand {

    private static final int PAGE_SIZE = 10;

    @Override
    public void execute(CommandSender sender, String[] args) {
        Build_Mute_List(sender, 1);
    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new MuteListArgs());
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

    public static void Build_Mute_List(CommandSender sender, Integer pageNum) {
        String baseCommand = "/" + Ari.instance.getName() + " mute list ";

        ConfigUtils.t("function.mute.list-requesting").thenAccept(component -> Ari.instance.getScheduler().run(i -> sender.sendMessage(component)))
        .thenCompose(e -> Ari.REPOSITORY_MANAGER.mutes().findAll(Query.of(MutePlayer.class).orderByDesc(MutePlayer::getId)))
        .thenCompose(records -> {
            long now = System.currentTimeMillis();
            List<MutePlayer> active = new ArrayList<>();
            for (MutePlayer record : records) {
                if (record.getEndTime() <= now) {
                    Ari.REPOSITORY_MANAGER.mutes().delete(Query.of(MutePlayer.class).eq(MutePlayer::getId, record.getId()));
                } else {
                    active.add(record);
                }
            }

            if (active.isEmpty()) {
                Ari.instance.getScheduler().run(i -> sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.page-change.none-next"))));
                return CompletableFuture.completedFuture(null);
            }

            int total = active.size();
            int totalPages = (total + PAGE_SIZE - 1) / PAGE_SIZE;
            final int page = Math.min(pageNum, totalPages);
            int from = (page - 1) * PAGE_SIZE;
            int to = Math.min(from + PAGE_SIZE, total);
            List<MutePlayer> pageRecords = active.subList(from, to);

            ComponentListPage dataPage = Ari.DATA_SERVICE.createComponentDataPage(
                    ConfigUtils.tAfter("function.mute.page-title"),
                    baseCommand + (page == 1 ? page : page - 1),
                    baseCommand + (page + 1),
                    page,
                    totalPages,
                    total);

            List<CompletableFuture<Component>> lineFutures = new ArrayList<>();

            for (MutePlayer mutePlayer : pageRecords) {
                String uuid = mutePlayer.getPlayerUUID();
                OfflinePlayer offlinePlayer = PlayerCache.getPlayer(UUID.fromString(uuid));
                lineFutures.add(ConfigUtils.tList("server.player.mute.list-show", offlinePlayer).thenCombine(ConfigUtils.t("server.player.mute.unable-record", offlinePlayer), (e, i) -> {
                    Component t = e;
                    if (offlinePlayer.getName() == null) {
                        t = t.appendNewline().append(i);
                    }
                    return t;
                }));
            }
            return CompletableFuture.allOf(lineFutures.toArray(new CompletableFuture[0])).thenApply(v -> {
                lineFutures.stream().map(CompletableFuture::join).forEach(dataPage::addLine);
                return dataPage;
            });
        }).thenAccept(dataPage -> {
            if (dataPage != null) {
                Ari.instance.getScheduler().run(i -> sender.sendMessage(dataPage.build()));
            }
        }).exceptionally(ex -> {
            Ari.instance.getLog().error(ex, "query mute list error.");
            ConfigUtils.t("function.mute.list-request-error").thenAccept(msg -> Ari.instance.getScheduler().run(i -> sender.sendMessage(msg)));
            return null;
        });
    }

}