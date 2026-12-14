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

    // LOW：在聊天格式化/冷却（NORMAL）与第三方监听器之前取消，避免冷却被无效消耗、消息泄漏给外部插件
    @EventHandler(priority = EventPriority.LOW)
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