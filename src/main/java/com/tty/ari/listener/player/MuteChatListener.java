package com.tty.ari.listener.player;

import com.tty.ari.Ari;
import com.tty.ari.configuration.ChatConfig;
import com.tty.ari.dto.state.player.MuteState;
import com.tty.ari.states.MuteStateService;
import com.tty.ari.tool.ConfigUtils;
import io.papermc.paper.event.player.AsyncChatEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.util.List;

public class MuteChatListener implements Listener {

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onChat(AsyncChatEvent event) {
        ChatConfig chatConfig = Ari.instance.getConfigurationManager().get(ChatConfig.class);
        if (!chatConfig.isMuteEnable()) return;

        Player player = event.getPlayer();
        if (Ari.PERMISSION_SERVICE.hasPermission(player, "ari.mute.bypass")) return;

        List<MuteState> states = Ari.instance.getStatusManager().get(MuteStateService.class).getStates(player);
        if (states.isEmpty()) return;

        event.setCancelled(true);
        ConfigUtils.t("function.mute.player-muted", player).thenAccept(component -> Ari.instance.getScheduler().runAtEntity(player, task -> player.sendMessage(component), null));
    }

}