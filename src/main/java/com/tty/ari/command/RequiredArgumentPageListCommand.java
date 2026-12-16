package com.tty.ari.command;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.tty.api.annotations.command.InfoMessages;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.BaseRequiredArgumentPageListCommand;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.dto.ComponentListPage;
import com.tty.ari.Ari;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;


@InfoMessages(base = CommandInfoMessages.class, page = CommandPageInfoMessages.class)
public abstract class RequiredArgumentPageListCommand<E> extends BaseRequiredArgumentPageListCommand<E> {

    private final String baseCommand;

    protected RequiredArgumentPageListCommand(LiteralArgumentCommand parent) {
        super(Ari.instance);
        CommandMeta meta = parent.getClass().getAnnotation(CommandMeta.class);
        String pkg = parent.getClass().getPackage().getName();
        String group = pkg.substring(pkg.lastIndexOf('.') + 1);
        this.baseCommand = "/" + Ari.instance.getName() + " " + group + " " + meta.displayName() + " ";
    }

    @Override
    protected boolean havePermission(CommandSender sender, String permission) {
        return Ari.PERMISSION_SERVICE.hasPermission(sender, permission);
    }

    //页码参数类型
    @Override
    protected @NotNull ArgumentType<Integer> argumentType() {
        return IntegerArgumentType.integer(1);
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        return null;
    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    //页脚标题语言key
    protected abstract Component pageTitleComponent();

    //分页页脚
    @Override
    protected @NotNull ComponentListPage dataPage(long current, long total, long totalPages) {
        return Ari.DATA_SERVICE.createComponentDataPage(
                this.pageTitleComponent(),
                this.baseCommand + (current == 1 ? current : current - 1),
                this.baseCommand + (current + 1),
                (int) current,
                (int) totalPages,
                (int) total);
    }

}
