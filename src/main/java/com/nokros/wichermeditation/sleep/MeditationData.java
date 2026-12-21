package com.nokros.wichermeditation.sleep;

import java.util.Set;
import java.util.UUID;
import java.util.HashSet;

public class MeditationData {

    private static final Set<UUID> MEDITATING = new HashSet<>();
    private static final Set<UUID> ALLOWED_TO_START = new HashSet<>();


    public static void start(UUID uuid) {
        MEDITATING.add(uuid);
    }


    public static void stop(UUID uuid) {
        MEDITATING.remove(uuid);
    }


    public static boolean isMeditating(UUID uuid) {
        return MEDITATING.contains(uuid);
    }

    public static void allowStart(UUID uuid) {
        ALLOWED_TO_START.add(uuid);
    }

    public static boolean isStarting(UUID uuid) {
        return ALLOWED_TO_START.contains(uuid);
    }

    public static boolean consumeStartPermission(UUID uuid) {
        return ALLOWED_TO_START.remove(uuid);
    }
}
