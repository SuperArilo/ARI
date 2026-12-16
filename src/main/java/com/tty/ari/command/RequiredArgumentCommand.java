package com.tty.ari.command;

import com.tty.api.command.BaseRequiredArgumentCommand;
import com.tty.api.utils.PublicFunctionUtils;
import com.tty.ari.Ari;
import com.tty.ari.states.PlayerVanishService;
import com.tty.api.annotations.command.InfoMessages;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;
import java.util.stream.Collectors;



@InfoMessages(base = CommandInfoMessages.class)
public abstract class RequiredArgumentCommand<T> extends BaseRequiredArgumentCommand<T> {

    private static final Pattern ENTITY_ID_PATTERN = Pattern.compile("^[a-zA-Z0-9\\u4e00-\\u9fa5]+$");

    protected RequiredArgumentCommand() {
        super(Ari.instance);
    }

    @Override
    protected boolean havePermission(CommandSender sender, String permission) {
        return Ari.PERMISSION_SERVICE.hasPermission(sender, permission);
    }

    protected static CompletableFuture<Set<String>> getPlayerList(CommandSender sender, String content, boolean excludeMyself) {
        CompletableFuture<Set<String>> future = new CompletableFuture<>();
        Set<String> collect = Bukkit.getServer().getOnlinePlayers().stream()
                .filter(i -> {
                    if (!excludeMyself) {
                        return Ari.instance.getStatusManager().get(PlayerVanishService.class).isNotHaveState(i);
                    } else {
                        return Ari.instance.getStatusManager().get(PlayerVanishService.class).isNotHaveState(i) && !sender.getName().equals(i.getName());
                    }
                })
                .map(Player::getName)
                .collect(Collectors.toSet());
        if (collect.isEmpty()) return CompletableFuture.completedFuture(Collections.emptySet());
        future.complete(PublicFunctionUtils.tabList(content, collect));
        return future;
    }

    protected boolean checkEntityId(String value) {
        return value != null && ENTITY_ID_PATTERN.matcher(value).matches();
    }

}
