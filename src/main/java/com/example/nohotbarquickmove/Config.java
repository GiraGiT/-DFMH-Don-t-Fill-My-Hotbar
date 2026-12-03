package com.example.nohotbarquickmove;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue QUICK_MOVE = BUILDER
            .comment("true = Shift+клик не кладёт предметы в хотбар")
            .define("quickMove", true);

    public static final ModConfigSpec.BooleanValue PICKUP = BUILDER
            .comment("true = подбираемые предметы не попадают в пустые слоты хотбара")
            .define("pickupNoHotbar", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}