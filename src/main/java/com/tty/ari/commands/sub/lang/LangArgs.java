package com.tty.ari.commands.sub.lang;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.ari.Ari;
import com.tty.ari.command.RequiredArgumentCommand;
import com.tty.ari.enumType.lang.PlaceholderLang;
import com.tty.ari.tool.ConfigUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Pattern;

@CommandMeta(displayName = "code (string)", permission = "ari.command.lang", tokenLength = 2, allowConsole = true)
@ArgumentCommand(isSuggests = true)
public class LangArgs extends RequiredArgumentCommand<String> {

    private static final Pattern LANG_CODE_PATTERN = Pattern.compile("^[a-zA-Z0-9_-]+$");

    @Override
    protected @NotNull ArgumentType<String> argumentType() {
        return StringArgumentType.word();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        return CompletableFuture.completedFuture(availableLangs());
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        String code = args[1];
        if (!LANG_CODE_PATTERN.matcher(code).matches() || !langFile(code).exists()) {
            sender.sendMessage(ConfigUtils.tAfter("lang.not-found", Map.of(
                    PlaceholderLang.LANG_CODE_UNRESOLVED.getType(), Component.text(code),
                    PlaceholderLang.AVAILABLE_LANGS_UNRESOLVED.getType(), Component.text(String.join(", ", availableLangs()))
            )));
            return;
        }
        Ari.instance.getConfig().set("lang", code);
        Ari.instance.saveConfig();
        Ari.instance.reload(sender);
        sender.sendMessage(ConfigUtils.tAfter("lang.switched", Map.of(PlaceholderLang.LANG_CODE_UNRESOLVED.getType(), Component.text(code))));
    }

    private File langFile(String code) {
        return new File(Ari.instance.getDataFolder(), "lang" + File.separator + code + ".yml");
    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

    private Set<String> availableLangs() {
        File langDir = new File(Ari.instance.getDataFolder(), "lang");
        File[] files = langDir.listFiles((dir, name) -> name.endsWith(".yml"));
        Set<String> result = new TreeSet<>();
        if (files != null) {
            for (File file : files) {
                result.add(file.getName().substring(0, file.getName().length() - ".yml".length()));
            }
        }
        return result;
    }

}
