package com.delta.plugins.towerDefense.event;

import com.delta.plugins.towerDefense.event.definition.TowerDefStartEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class TowerDefEvents implements Listener {
    static int raidWave = 0;

    //example event
    @EventHandler
    void onTowerStart(TowerDefStartEvent ev){
        raidWave = 0;
    }

}
