package com.tty.ari.command;

import com.tty.api.command.InfoMessageListener;
import com.tty.ari.Ari;
import net.kyori.adventure.text.Component;

import java.util.concurrent.CompletableFuture;

public class CommandInfoMessages implements InfoMessageListener {

    @Override
    public CompletableFuture<Component> tokenNotAllow() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("function.public.fail"), null);
    }

    @Override
    public CompletableFuture<Component> onlyUseInGame() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("function.public.not-player"), null);
    }

    @Override
    public CompletableFuture<Component> disableInGame() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("base.command.disabled"), null);
    }

    @Override
    public CompletableFuture<Component> taskAlreadyExits() {
        return Ari.instance.getEngine().render(Ari.DATA_SERVICE.getValue("base.task.already-exits"), null);
    }

}
