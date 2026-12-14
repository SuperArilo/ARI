package com.tty.ari.commands.args.mute;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.persistence.CachedRepository;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.RequiredArgumentCommand;
import com.tty.ari.configuration.ChatConfig;
import com.tty.ari.entity.MutePlayer;
import com.tty.ari.states.MuteStateService;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "player name or uuid (string)", permission = "ari.command.mute", tokenLength = 3, allowConsole = true)
@ArgumentCommand(isSuggests = true)
public class MuteRemovePlayer extends RequiredArgumentCommand<String> {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

    @Override
    protected @NotNull ArgumentType<String> argumentType() {
        return StringArgumentType.string();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        // 独立根命令 /mute remove <玩家>：args = [mute, remove, <部分输入>]，玩家参数在索引 2
        if (args.length == 2) return RequiredArgumentCommand.getPlayerList(sender, "", false);
        return RequiredArgumentCommand.getPlayerList(sender, args[2], false);
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (args.length != 3) return;
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(args[2]);
        if (offlinePlayer == null) {
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-player.not-exist")));
            return;
        }

        UUID uuid = offlinePlayer.getUniqueId();
        CachedRepository<MutePlayer, Long> mutes = Ari.REPOSITORY_MANAGER.mutes();
        Query<MutePlayer> query = Query.of(MutePlayer.class).eq(MutePlayer::getPlayerUUID, uuid.toString());

        mutes.findOne(query).thenCompose(existing -> {
            if (existing.isEmpty()) {
                return ConfigUtils.t("function.mute.not-muted").thenApply(m -> {
                    sender.sendMessage(m);
                    return false;
                });
            }
            return mutes.delete(query).thenApply(deleted -> {
                if (deleted == null || deleted <= 0) {
                    ConfigUtils.t("function.mute.not-muted").thenAccept(sender::sendMessage);
                    return false;
                }
                // 删除确认成功后才停止状态机倒计时
                if (offlinePlayer instanceof Player target) {
                    Ari.instance.getStatusManager().get(MuteStateService.class).stopStateByOwner(target);
                }
                this.notifyResult(sender, offlinePlayer);
                return true;
            });
        }).exceptionally(e -> {
            ConfigUtils.t("function.mute.not-muted").thenAccept(sender::sendMessage);
            Ari.instance.getLog().error(e);
            return null;
        });
    }

    private void notifyResult(CommandSender sender, OfflinePlayer target) {
        if (target instanceof Player player && player.isOnline()) {
            ConfigUtils.t("function.mute.released", player).thenAccept(component ->
                    Ari.instance.getScheduler().runAtEntity(player, task -> player.sendMessage(component), null));
        }
        if (Ari.instance.getConfigurationManager().get(ChatConfig.class).isMuteNotifyAdmins()) {
            ConfigUtils.t("function.mute.unmute-success", target).thenAccept(component -> Ari.instance.getScheduler().run(task -> Bukkit.getServer().getOnlinePlayers().stream().filter(i -> !i.getUniqueId().equals(target.getUniqueId())).forEach(i -> i.sendMessage(component))));
        }
        ConfigUtils.t("function.mute.unmute-success", target).thenAccept(component -> Ari.instance.getScheduler().run(task -> sender.sendMessage(component)));
    }

}