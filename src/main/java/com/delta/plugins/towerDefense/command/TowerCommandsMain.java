package com.delta.plugins.towerDefense.command;

import com.delta.plugins.towerDefense.event.definition.TowerDefStartEvent;
import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.EntitySelectorArgument;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class TowerCommandsMain {


    public static CommandAPICommand cmd = new CommandAPICommand("towerdefense")
            .withSubcommand(getStartCommand());

    static CommandAPICommand getStartCommand() {
        return new CommandAPICommand("start")
                .withArguments(new EntitySelectorArgument.OnePlayer("fighter"))
                .executesPlayer((player, args) -> {
                    // Get the fighter player from the arguments
                    Player fighter = (org.bukkit.entity.Player) args.get("fighter");
                    // Here you can implement the logic to start the tower defense game
                    player.sendMessage("Starting tower defense game with fighter: " + fighter.getName());
                    List<Player> defenders = List.of(Bukkit.getOnlinePlayers().stream()
                            .filter(p -> !p.equals(fighter)).toArray(Player[]::new)); // Get all online players except the fighter
                    TowerDefStartEvent startEvent = new TowerDefStartEvent(fighter, defenders); // You can pass the list of defenders if needed
                    Bukkit.getPluginManager().callEvent(startEvent);
                });
    }

}
