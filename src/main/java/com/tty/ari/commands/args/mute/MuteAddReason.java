package com.tty.ari.commands.args.mute;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.enumType.Operator;
import com.tty.api.persistence.CachedRepository;
import com.tty.api.persistence.query.Query;
import com.tty.ari.Ari;
import com.tty.ari.command.RequiredArgumentCommand;
import com.tty.ari.configuration.ChatConfig;
import com.tty.ari.dto.state.player.MuteState;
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
import java.util.concurrent.TimeUnit;

@CommandMeta(displayName = "reason (string)", permission = "ari.command.mute", tokenLength = 8, allowConsole = true)
@ArgumentCommand
public class MuteAddReason extends RequiredArgumentCommand<String> {

    private static final TimeUnit[] TIME_UNITS = {TimeUnit.DAYS, TimeUnit.HOURS, TimeUnit.MINUTES, TimeUnit.SECONDS};

    @Override
    protected @NotNull ArgumentType<String> argumentType() {
        return StringArgumentType.greedyString();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        return CompletableFuture.completedFuture(Set.of());
    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (args.length != 8) return;
        OfflinePlayer offlinePlayer = PlayerCache.getPlayer(args[2]);
        if (offlinePlayer == null) {
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-player.not-exist")));
            return;
        }

        UUID uuid = offlinePlayer.getUniqueId();

        if (sender instanceof Player senderPlayer && senderPlayer.getUniqueId().equals(uuid)) {
            sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.command.self-not-allowed")));
            return;
        }

        CachedRepository<MutePlayer, Long> mutes = Ari.REPOSITORY_MANAGER.mutes();
        Query<MutePlayer> query = Query.of(MutePlayer.class).eq(MutePlayer::getPlayerUUID, uuid.toString());

        mutes.findOne(query).thenCompose(existing -> {
            if (existing.isPresent() && existing.get().getEndTime() > System.currentTimeMillis()) {
                return ConfigUtils.t("function.mute.already-muted").thenApply(m -> {
                    sender.sendMessage(m);
                    return false;
                });
            }

            long now = System.currentTimeMillis();
            long total = 0;

            for (int i = 0; i < TIME_UNITS.length; i++) {
                String aCase = TIME_UNITS[i].name().toLowerCase();
                try {
                    String arg = args[3 + i];
                    if (arg.length() > 4) {
                        sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-edit.number.exceed-limit") + " " + aCase));
                        return CompletableFuture.completedFuture(false);
                    }
                    int value = Integer.parseInt(arg);
                    if (value < 0) return CompletableFuture.completedFuture(false);
                    total = Math.addExact(total, TIME_UNITS[i].toMillis(value));
                } catch (Exception e) {
                    sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-edit.number.format-error") + " " + aCase));
                    return CompletableFuture.completedFuture(false);
                }
            }

            if (total <= 0) {
                sender.sendMessage(Ari.instance.getEngine().directRender(Ari.DATA_SERVICE.getValue("base.on-edit.number.format-error") + " duration"));
                return CompletableFuture.completedFuture(false);
            }

            MutePlayer mutePlayer = new MutePlayer();
            mutePlayer.setPlayerUUID(uuid.toString());
            mutePlayer.setOperator(Operator.getOperator(sender).toString());
            mutePlayer.setReason(args[7]);
            mutePlayer.setStartTime(now);
            mutePlayer.setEndTime(now + total);

            CompletableFuture<?> clean = existing.isPresent() ? mutes.delete(query) : CompletableFuture.completedFuture(null);
            return clean.thenCompose(i -> mutes.insert(mutePlayer)).thenApply(created -> {
                if (created == null) return false;
                if (offlinePlayer instanceof Player target && target.isOnline()) {
                    Ari.instance.getStatusManager().get(MuteStateService.class).addState(new MuteState(target, mutePlayer.getEndTime(), mutePlayer.getReason()));
                }
                this.notifyResult(sender, offlinePlayer);
                return true;
            });
        }).exceptionally(e -> {
            ConfigUtils.t("function.mute.mute-failure").thenAccept(sender::sendMessage);
            Ari.instance.getLog().error(e);
            return null;
        });
    }

    private void notifyResult(CommandSender sender, OfflinePlayer target) {
        if (target instanceof Player player && player.isOnline()) {
            ConfigUtils.t("function.mute.player-muted", player).thenAccept(component -> Ari.instance.getScheduler().runAtEntity(player, task -> player.sendMessage(component), null));
        }

        if (Ari.instance.getConfigurationManager().get(ChatConfig.class).isMuteNotifyAdmins()) {
            ConfigUtils.t("function.mute.broadcast", target).thenAccept(component -> Ari.instance.getScheduler().run(task -> Bukkit.getServer().getOnlinePlayers().stream().filter(i -> !i.getUniqueId().equals(target.getUniqueId())).forEach(i -> i.sendMessage(component))));
        }

        ConfigUtils.t("function.mute.mute-success", target).thenAccept(component -> Ari.instance.getScheduler().run(task -> sender.sendMessage(component)));
    }

}