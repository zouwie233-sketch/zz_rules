package com.zz.rules;

import com.mojang.logging.LogUtils;
import com.zz.rules.diagnostics.ZZRulesEventDiagnostics;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(ZZRules.MOD_ID)
public final class ZZRules {
    public static final String MOD_ID = "zz_rules";
    public static final String VERSION = "1.0.8";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ZZRules() {
        LOGGER.info("[ZZ Rules {}] @Mod entrypoint constructed. NeoForge main mod constructor is running.", VERSION);
        LOGGER.info("[ZZ Rules {}] Ball Lightning full cast trace enabled: AbstractSpell, Scroll.use, cast packets, entity join, projectile tick, speed=1.5, bounceLimit=20, lifetime=300 ticks, no global entity scan, no Iron's compile dependency.", VERSION);
        NeoForge.EVENT_BUS.register(new ZZRulesEventDiagnostics());
    }
}
