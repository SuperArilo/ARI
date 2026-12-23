package com.tty.ari.commands;

import com.tty.ari.command.LiteralArgumentCommand;
import com.tty.ari.commands.sub.About;
import com.tty.ari.commands.sub.Debug;
import com.tty.ari.commands.sub.Lang;
import com.tty.ari.commands.sub.Reload;
import com.tty.api.annotations.command.CommandMeta;
import com.tty.api.annotations.command.LiteralCommand;
import com.tty.api.command.SuperHandsomeCommand;
import org.bukkit.command.CommandSender;

import java.util.List;

@CommandMeta(displayName = "ari", allowConsole = true, tokenLength = 1)
@LiteralCommand
public class ari extends LiteralArgumentCommand {

    @Override
    public List<SuperHandsomeCommand> thenCommands() {
        return List.of(
            new back(),
            new home(),
            new itemlore(),
            new itemname(),
            new itemshow(),
            new inv(),
            new rtp(),
            new sethome(),
            new setspawn(),
            new setwarp(),
            new spawn(),
            new time(),
            new tpa(),
            new tpaaccept(),
            new tpahere(),
            new maintenance(),
            new tparefuse(),
            new warp(),
            new zako(),
            new infinitytotem(),
            new enderchest(),
            new enchant(),
            new Server(),
            new About(),
            new afk(),
            new vanish(),
            new Nick(),
            new TeleportToPlayer(),
            new GameMode(),
            new Weather(),
            new mute(),
            new Debug(),
            new Reload(),
            new Lang(),
            new rank()
        );
    }

    @Override
    public void execute(CommandSender sender, String[] args) {}

    @Override
    protected boolean isEnableInGame() {
        return true;
    }

}
