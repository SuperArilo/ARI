package com.tty.ari.command;

import com.tty.api.command.InfoPageMessageListener;
import com.tty.ari.Ari;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.concurrent.CompletableFuture;

public class CommandPageInfoMessages implements InfoPageMessageListener {

    @Override
    public CompletableFuture<Component> onRequestingText() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("base.page-change.requesting"), null);
    }

    @Override
    public CompletableFuture<Component> onRequestErrorText(CommandSender sender) {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("base.page-change.request-error"), sender instanceof Player p ? p : null);
    }

    @Override
    public CompletableFuture<Component> onNoDataNextText() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("base.page-change.none-next"), null);
    }

    @Override
    public CompletableFuture<Component> onInputFormatErrorText() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("base.on-edit.number.format-error"), null);
    }

}
