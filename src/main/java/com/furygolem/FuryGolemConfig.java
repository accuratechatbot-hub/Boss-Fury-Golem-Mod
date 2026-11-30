package com.furygolem;

import net.minecraftforge.common.ForgeConfigSpec;

public final class FuryGolemConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue BLOCK_DAMAGE;
    public static final ForgeConfigSpec.BooleanValue REALITY_WARP;
    public static final ForgeConfigSpec.BooleanValue SUMMON_MINIONS;
    public static final ForgeConfigSpec.DoubleValue MAX_DAMAGE_PER_HIT;
    public static final ForgeConfigSpec.DoubleValue DAMAGE_MULTIPLIER;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("fury_golem");
        BLOCK_DAMAGE = b.comment("Allow the Fury Golem's explosions and beams to destroy blocks (still requires the mobGriefing gamerule).")
                .define("blockDamage", true);
        REALITY_WARP = b.comment("Allow Reality Warp to rewrite the terrain into magma, netherrack and blackstone (requires blockDamage and mobGriefing).")
                .define("realityWarp", true);
        SUMMON_MINIONS = b.comment("Allow the Fury Golem to summon its Parademon (Vex) horde.")
                .define("summonMinions", true);
        MAX_DAMAGE_PER_HIT = b.comment("The most raw damage the Fury Golem can take from a single hit. Stops one-shot weapons.")
                .defineInRange("maxDamagePerHit", 60.0D, 1.0D, 100000.0D);
        DAMAGE_MULTIPLIER = b.comment("Multiplier on every ability's damage. 1.0 is default, 0.5 is easier, 2.0 is brutal.")
                .defineInRange("damageMultiplier", 1.0D, 0.0D, 100.0D);
        b.pop();
        SPEC = b.build();
    }

    private FuryGolemConfig() {
    }
}
