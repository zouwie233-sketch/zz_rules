package com.zz.rules;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ZZRules.MOD_ID)
public final class ZZRules {
    public static final String MOD_ID = "zz_rules";
    public static final String VERSION = "1.0.9";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ZZRules() {
        LOGGER.info("[ZZ Rules {}] Loaded. Ball Lightning patch active: speed=1.5, bounceLimit=20, lifetime=300 ticks, renderer late-life scale retimed to 290/295. Diagnostics minimized.", VERSION);
    }
}
