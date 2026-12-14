package com.tty.ari.states;

import com.tty.api.persistence.query.Query;
import com.tty.api.state.StateService;
import com.tty.ari.Ari;
import com.tty.ari.dto.state.player.MuteState;
import com.tty.ari.entity.MutePlayer;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import org.bukkit.entity.Player;

import java.util.UUID;

public class MuteStateService extends StateService<MuteState> {

    public MuteStateService(long rate, long c, boolean isAsync) {
        super(rate, c, isAsync, Ari.instance);
    }

    @Override
    protected boolean canAddState(MuteState state) {
        return this.isNotHaveState(state.getOwner());
    }

    @Override
    protected void loopExecution(MuteState state) {
    }

    @Override
    protected void abortAddState(MuteState state) {
    }

    @Override
    protected void passAddState(MuteState state) {
    }

    @Override
    protected void onEarlyExit(MuteState state) {
    }

    @Override
    protected void onFinished(MuteState state) {
        if (!(state.getOwner() instanceof Player player)) return;
        String uuid = player.getUniqueId().toString();
        Ari.REPOSITORY_MANAGER.mutes().delete(Query.of(MutePlayer.class).eq(MutePlayer::getPlayerUUID, uuid)).whenComplete((deleted, err) -> {
            if (err != null) {
                Ari.instance.getLog().warn(err, "delete expired mute record of uuid {} error.", uuid);
                return;
            }
            if (!player.isOnline()) return;
            Ari.instance.getScheduler().runAtEntity(player, task -> ConfigUtils.t("function.mute.released", player).thenAccept(player::sendMessage), null);
        });
    }

    @Override
    protected void onServiceAbort(MuteState state) {}

    @Override
    public void onReload() {
        long now = System.currentTimeMillis();
        Ari.REPOSITORY_MANAGER.mutes().findAll(Query.of(MutePlayer.class)).thenAccept(records -> {
            for (MutePlayer record : records) {
                if (record.getEndTime() <= now) continue;
                if (!(PlayerCache.getPlayer(UUID.fromString(record.getPlayerUUID())) instanceof Player player) || !player.isOnline()) continue;
                this.addState(new MuteState(player, record.getEndTime(), record.getReason()));
            }
        }).whenComplete((v, err) -> {
            if (err != null) {
                Ari.instance.getLog().warn(err, "rebuild mute states on reload error.");
            }
        });
    }

}