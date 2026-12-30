package com.delta.plugins.towerDefense.event.definition;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class TowerDefStartEvent extends Event {
    private static final HandlerList HANDLERS_LIST = new HandlerList();
    @Override
    public @NonNull HandlerList getHandlers() { return HANDLERS_LIST; }
    public static HandlerList getHandlerList() {
        return HANDLERS_LIST;
    }

    final Player figher;
    final List<Player> defenders;

    public TowerDefStartEvent(Player figher, List<Player> defenders) {
        this.figher = figher;
        this.defenders = defenders;
    }

    public List<Player> getDefenders() {
        return defenders;
    }

    public Player getFigher() {
        return figher;
    }
}
