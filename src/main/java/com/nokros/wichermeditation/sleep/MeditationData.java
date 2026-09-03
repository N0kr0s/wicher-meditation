package com.nokros.wichermeditation.sleep;

import java.util.Set;
import java.util.UUID;
import java.util.HashSet;

public class MeditationData {

    private static final Set<UUID> MEDITATING = new HashSet<>();


    public static void start(UUID uuid) {
        MEDITATING.add(uuid);
    }


    public static void stop(UUID uuid) {
        MEDITATING.remove(uuid);
    }


    public static boolean isMeditating(UUID uuid) {
        return MEDITATING.contains(uuid);
    }
}