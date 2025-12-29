package com.anonymouslyfast.foreignEssentials.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.EntitySelectorArgument;
import net.kyori.adventure.text.minimessage.translation.Argument;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

import java.util.Locale;

public class GameModeCommands {

    private final String BASE_PERMISSION = "foreignessentials.gamemode";
    private final String NO_PERMISSION_CALLBACK = "Hey! You have no permission to execute this command.";
    private final String PLAYER_FAIL_CALLBACK = "The specified player doesn't exist, or is not online.";

    public void registerCommands() {
        gameModeCommandTemplate("gmc", GameMode.CREATIVE).register();
        gameModeCommandTemplate("gms", GameMode.SURVIVAL).register();
        gameModeCommandTemplate("gma", GameMode.ADVENTURE).register();
        gameModeCommandTemplate("gmsp", GameMode.SPECTATOR).register();
    }

    private CommandAPICommand gameModeCommandTemplate(String commmandName, GameMode gameMode) {
        final String PERMISSION = BASE_PERMISSION + "." + gameMode.name().toLowerCase(Locale.ROOT);
        final String SET_OTHERS_PERMISSION = PERMISSION + ".others";
        final String USAGE = "/" + commmandName + " [<player>]";
        return new CommandAPICommand(commmandName)
                .withPermission(PERMISSION)
                .withOptionalArguments(new EntitySelectorArgument.OnePlayer("player"))
                .withUsage(USAGE)

                .executesPlayer((player, args) -> {
                    Player subject = (Player) args.get("player");
                    if (subject != null) {
                        if (!player.hasPermission(SET_OTHERS_PERMISSION)) {
                            player.sendMessage(NO_PERMISSION_CALLBACK);
                        } else {
                            changeGameMode(player, subject, gameMode);
                        }
                    } else {
                        if (args.count() > 0) {
                            player.sendMessage(PLAYER_FAIL_CALLBACK);
                        } else {
                            changeGameMode(player, gameMode);
                        }
                    }
                })

                .executesConsole((console, args) -> {
                    Player subject = (Player) args.get("player");
                    if (subject != null) {
                        changeGameMode(subject, gameMode);
                    } else {
                       console.sendMessage(PLAYER_FAIL_CALLBACK);
                    }
                });
    }

    private void changeGameMode(Player player, GameMode gameMode) {
        player.setGameMode(gameMode);
        player.sendMessage("Successfully set your gamemode to: " + gameMode.name().toLowerCase(Locale.ROOT) + "!");
    }

    private void changeGameMode(Player player, Player subject, GameMode gameMode) {
        subject.setGameMode(gameMode);
        player.sendMessage("Successfully set " + subject.getName() + "'s gamemode to: " + gameMode.name().toLowerCase(Locale.ROOT) + "!");
        subject.sendMessage("Your gamemode has been changed to: "
                + gameMode.name().toLowerCase(Locale.ROOT) + " by " + player.getName() + "!");
    }

}
