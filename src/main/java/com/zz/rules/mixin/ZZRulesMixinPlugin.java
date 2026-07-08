package com.zz.rules.mixin;

import com.zz.rules.ZZRules;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public final class ZZRulesMixinPlugin implements IMixinConfigPlugin {
    private static final String BALL_LIGHTNING = "io.redspace.ironsspellbooks.entity.spells.ball_lightning.BallLightning";
    private static final String BALL_LIGHTNING_RENDERER = "io.redspace.ironsspellbooks.entity.spells.ball_lightning.BallLightningRenderer";

    @Override
    public void onLoad(String mixinPackage) {
        ZZRules.LOGGER.info("[ZZ Rules {}] Mixin plugin loaded. Compact patch mode.", ZZRules.VERSION);
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (BALL_LIGHTNING.equals(targetClassName)) {
            return true;
        }
        if (BALL_LIGHTNING_RENDERER.equals(targetClassName)) {
            return FMLEnvironment.dist == Dist.CLIENT;
        }
        return false;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
        // Intentionally quiet. 1.0.9 removes the heavy diagnostic spam from 1.0.8.
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        // Intentionally quiet.
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        // Intentionally quiet.
    }
}
