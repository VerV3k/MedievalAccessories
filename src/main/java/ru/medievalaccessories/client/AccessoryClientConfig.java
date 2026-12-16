package ru.medievalaccessories.client;

import net.minecraftforge.common.ForgeConfigSpec;

public final class AccessoryClientConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    private static final ForgeConfigSpec.DoubleValue HEIGHT_OFFSET;

    public static final ForgeConfigSpec SPEC;

    static {
        BUILDER.push("head_accessories");
        HEIGHT_OFFSET = BUILDER
            .comment("Vertical offset of your head accessory in model pixels. Positive values move it down.")
            .defineInRange("heightOffset", 0.0D, -8.0D, 8.0D);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private AccessoryClientConfig() {}

    public static double getHeightOffset() {
        return HEIGHT_OFFSET.get();
    }

    public static void adjustHeight(double delta) {
        HEIGHT_OFFSET.set(Math.max(-8.0D, Math.min(8.0D, HEIGHT_OFFSET.get() + delta)));
    }

    public static void resetHeight() {
        HEIGHT_OFFSET.set(0.0D);
    }
}
