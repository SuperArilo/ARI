package com.tty.ari.dto.state.player;

import com.tty.api.state.State;
import lombok.Getter;
import org.bukkit.entity.Player;

public class MuteState extends State {

    @Getter
    private final String reason;

    public MuteState(Player owner, long endTime, String reason) {
        super(owner, (int) Math.max(0L, (endTime - System.currentTimeMillis()) / 1000L));
        this.reason = reason;
    }

}