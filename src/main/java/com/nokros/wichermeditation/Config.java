package com.nokros.wichermeditation;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue FIRST_PERSON_ANIMATION = BUILDER
            .comment("Animate the camera and arms during first-person meditation.")
            .define("firstPersonAnimation", true);

    static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {}
}
