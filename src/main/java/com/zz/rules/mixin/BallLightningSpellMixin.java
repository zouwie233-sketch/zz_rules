package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "io.redspace.ironsspellbooks.spells.lightning.BallLightningSpell", remap = false)
public abstract class BallLightningSpellMixin {
    @Inject(method = "<init>", at = @At("RETURN"), require = 0, remap = false)
    private void zzRules$constructor(CallbackInfo ci) {
        ZZRulesDiagnostics.logOnce("BallLightningSpell.<init>", "BallLightningSpell constructor ACTIVE. class={}", this.getClass().getName());
    }

    @Inject(
            method = "onCast(Lnet/minecraft/world/level/Level;ILnet/minecraft/world/entity/LivingEntity;Lio/redspace/ironsspellbooks/api/spells/CastSource;Lio/redspace/ironsspellbooks/api/magic/MagicData;)V",
            at = @At("HEAD"),
            require = 0,
            remap = false
    )
    private void zzRules$onCastHead(Level level, int spellLevel, LivingEntity caster, @Coerce Object castSource, @Coerce Object magicData, CallbackInfo ci) {
        ZZRulesDiagnostics.logInfo("BallLightningSpell.onCast HEAD ACTIVE. spellLevel={} casterClass={} castSource={} magicDataClass={} side={}", spellLevel, ZZRulesDiagnostics.safeClassName(caster), castSource, ZZRulesDiagnostics.safeClassName(magicData), level == null ? "<null-level>" : level.isClientSide() ? "CLIENT" : "SERVER");
    }

    @Inject(
            method = "onCast(Lnet/minecraft/world/level/Level;ILnet/minecraft/world/entity/LivingEntity;Lio/redspace/ironsspellbooks/api/spells/CastSource;Lio/redspace/ironsspellbooks/api/magic/MagicData;)V",
            at = @At("RETURN"),
            require = 0,
            remap = false
    )
    private void zzRules$onCastReturn(Level level, int spellLevel, LivingEntity caster, @Coerce Object castSource, @Coerce Object magicData, CallbackInfo ci) {
        ZZRulesDiagnostics.logInfo("BallLightningSpell.onCast RETURN ACTIVE. spellLevel={} casterClass={} castSource={} side={}", spellLevel, ZZRulesDiagnostics.safeClassName(caster), castSource, level == null ? "<null-level>" : level.isClientSide() ? "CLIENT" : "SERVER");
    }
}
