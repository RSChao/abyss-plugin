package com.delta.plugins.towerDefense.event.definition;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class TowerDefNextPhaseEvent extends Event {

    private static final HandlerList HANDLERS_LIST = new HandlerList();
    @Override
    public @NonNull HandlerList getHandlers() { return HANDLERS_LIST; }
    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    final Player figher;
    final List<Player> defenders;
    final int phase;

    public TowerDefNextPhaseEvent(Player figher, List<Player> defenders, int phase) {
        this.figher = figher;
        this.defenders = defenders;
        this.phase = phase;
    }

}
