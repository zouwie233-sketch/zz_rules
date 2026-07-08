package com.zz.rules.mixin;

import com.zz.rules.ZZRules;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public final class ZZRulesMixinPlugin implements IMixinConfigPlugin {
    private static final Set<String> TARGETS = Set.of(
            "io.redspace.ironsspellbooks.api.spells.AbstractSpell",
            "io.redspace.ironsspellbooks.spells.lightning.BallLightningSpell",
            "io.redspace.ironsspellbooks.item.Scroll",
            "io.redspace.ironsspellbooks.network.casting.CastPacket",
            "io.redspace.ironsspellbooks.network.casting.QuickCastPacket",
            "io.redspace.ironsspellbooks.network.casting.OnClientCastPacket",
            "io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile",
            "io.redspace.ironsspellbooks.entity.spells.ball_lightning.BallLightning"
    );

    @Override
    public void onLoad(String mixinPackage) {
        ZZRules.LOGGER.info("[ZZ Rules {}] Mixin plugin onLoad. mixinPackage={}", ZZRules.VERSION, mixinPackage);
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        boolean apply = TARGETS.contains(targetClassName);
        ZZRules.LOGGER.info("[ZZ Rules {}] shouldApplyMixin target={} mixin={} -> {}", ZZRules.VERSION, targetClassName, mixinClassName, apply);
        return apply;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
        ZZRules.LOGGER.info("[ZZ Rules {}] acceptTargets myTargets={} otherTargets.size={}", ZZRules.VERSION, myTargets, otherTargets == null ? -1 : otherTargets.size());
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        ZZRules.LOGGER.info("[ZZ Rules {}] preApply target={} mixin={}", ZZRules.VERSION, targetClassName, mixinClassName);
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        ZZRules.LOGGER.info("[ZZ Rules {}] postApply target={} mixin={}", ZZRules.VERSION, targetClassName, mixinClassName);
    }
}
