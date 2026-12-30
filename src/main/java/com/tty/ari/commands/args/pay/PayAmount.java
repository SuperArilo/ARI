package com.tty.ari.commands.args.pay;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.tty.api.annotations.command.ArgumentCommand;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.command.SuperHandsomeCommand;
import com.tty.api.utils.FormatUtils;
import com.tty.ari.Ari;
import com.tty.ari.command.RequiredArgumentCommand;
import com.tty.ari.enumType.lang.PlaceholderVault;
import com.tty.ari.tool.ConfigUtils;
import com.tty.ari.tool.PlayerCache;
import net.kyori.adventure.text.Component;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@CommandMeta(displayName = "amount (double)", permission = "ari.command.pay", tokenLength = 3)
@ArgumentCommand
public class PayAmount extends RequiredArgumentCommand<Double> {

    @Override
    protected @NotNull ArgumentType<Double> argumentType() {
        return DoubleArgumentType.doubleArg();
    }

    @Override
    public CompletableFuture<Set<String>> tabSuggestions(CommandSender sender, String[] args) {
        return null;
    }

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of();
    }

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (args.length != 3) return;
        Player player = (Player) sender;
        if (Ari.ECONOMY_SERVICE.isNull()) {
            ConfigUtils.t("server.message.no-economy", player).thenAccept(player::sendMessage);
            return;
        }
        OfflinePlayer target = PlayerCache.getPlayer(args[1]);
        if (target == null) {
            ConfigUtils.t("function.economy.target-not-exist", player).thenAccept(player::sendMessage);
            return;
        }
        if (target.getUniqueId().equals(player.getUniqueId())) {
            ConfigUtils.t("function.economy.self", player).thenAccept(player::sendMessage);
            return;
        }
        if (!(target instanceof Player targetPlayer)) {
            ConfigUtils.t("function.economy.target-offline", player).thenAccept(player::sendMessage);
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            ConfigUtils.t("function.economy.amount-error", player).thenAccept(player::sendMessage);
            return;
        }
        if (amount <= 0) {
            ConfigUtils.t("function.economy.amount-error", player).thenAccept(player::sendMessage);
            return;
        }
        if (!Ari.ECONOMY_SERVICE.hasEnoughBalance(player, amount)) {
            ConfigUtils.t("function.economy.not-enough", player).thenAccept(player::sendMessage);
            return;
        }
        EconomyResponse withdraw = Ari.ECONOMY_SERVICE.withdrawPlayer(player, amount);
        if (withdraw == null || !withdraw.transactionSuccess()) {
            ConfigUtils.t("function.economy.not-enough", player).thenAccept(player::sendMessage);
            return;
        }
        Ari.ECONOMY_SERVICE.depositPlayer(targetPlayer, amount);
        String amountText = FormatUtils.formatTwoDecimalPlaces(amount);
        String targetName = targetPlayer.getName();
        String senderName = player.getName();
        player.sendMessage(ConfigUtils.tAfter("function.economy.pay-success", Map.of(
                PlaceholderVault.PAY_AMOUNT_UNRESOLVED.getType(), Component.text(amountText),
                PlaceholderVault.PAY_TARGET_UNRESOLVED.getType(), Component.text(targetName)
        )));
        Ari.instance.getScheduler().runAtEntity(targetPlayer, task -> targetPlayer.sendMessage(
                ConfigUtils.tAfter("function.economy.pay-received", Map.of(
                        PlaceholderVault.PAY_AMOUNT_UNRESOLVED.getType(), Component.text(amountText),
                        PlaceholderVault.PAY_SENDER_UNRESOLVED.getType(), Component.text(senderName)
                ))
        ), null);
    }
}
