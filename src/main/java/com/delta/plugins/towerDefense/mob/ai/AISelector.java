package com.delta.plugins.towerDefense.mob.ai;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Zombie;

public class AISelector {

    public static void aiTest(Entity entity) {
        if(entity instanceof Zombie z) {
            // Add AI behavior for the zombie here
            z.setAI(false);
        }

    }

}
