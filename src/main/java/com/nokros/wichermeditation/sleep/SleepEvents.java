package com.nokros.wichermeditation.sleep;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.CanContinueSleepingEvent;

public class SleepEvents {

    @SubscribeEvent
    public void continueSleeping(CanContinueSleepingEvent event) {

        event.setContinueSleeping(true);

    }

}