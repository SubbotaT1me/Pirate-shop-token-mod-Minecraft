package com.subbotat1me.token;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue PIRATE_CHANCE;

    static {
        PIRATE_CHANCE = BUILDER
                .comment("Chance denominator (1 in X). Default 10000.")
                .translation("pstoken_mod.configuration.chance")
                .defineInRange("pirateChance", 10000, 1, 1000000);

        SPEC = BUILDER.build();
    }
}