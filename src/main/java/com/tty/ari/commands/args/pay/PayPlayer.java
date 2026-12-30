package com.tty.ari.commands.args.pay;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.command.RequiredArgumentCommand;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "player (string)", permission = "ari.command.pay", tokenLength = 2)
@ArgumentCommand(isSuggests = true)
public class PayPlayer extends RequiredArgumentCommand<String> {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(new PayAmount());
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

    @Override
    protected @NotNull ArgumentType<String> argumentType() {
        return StringArgumentType.word();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        return RequiredArgumentCommand.getPlayerList(sender, args.length > 1 ? args[1] : "", false);
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
    }
}