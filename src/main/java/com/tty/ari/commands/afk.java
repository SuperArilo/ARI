package com.tty.ari.commands;

import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.Ari;
import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.args.AfkArgs;
import com.tty.ari.dto.state.player.PlayerAFKState;
import com.tty.ari.states.PlayerAFKService;
import com.tty.ari.tool.ConfigUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;

@CommandMeta(displayName = "afk", permission = "ari.command.afk", tokenLength = 1)
@LiteralCommand(directExecute = true)
public class afk extends LiteralArgumentCommand {
    @Override
    public void execute(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) return;
        PlayerAFKService service = Ari.instance.getStatusManager().get(PlayerAFKService.class);
        if (service.hasExplicitPassAfk(player)) {
            ConfigUtils.t("server.player.afk.pass", player).thenAccept(player::sendMessage);
            return;
        }
        for (PlayerAFKState state : service.getStates(player)) {
            if (state.isAFK()) continue;
            state.afkNow();
        }
    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new AfkArgs());
    }

    @Override
    protected boolean isEnableInGame() {
        return Ari.instance.getConfig().getBoolean("server.afk.enable");
    }

}
