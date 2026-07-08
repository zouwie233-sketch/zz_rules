package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "io.redspace.ironsspellbooks.entity.spells.ball_lightning.BallLightning", remap = false)
public abstract class BallLightningMixin {
    @Unique private static boolean zz_rules$constructorLogged = false;
    @Unique private static boolean zz_rules$tickLogged = false;
    @Unique private static boolean zz_rules$speedLogged = false;
    @Unique private static boolean zz_rules$bounceLogged = false;
    @Unique private static boolean zz_rules$lifetimeLogged = false;

    @Inject(method = "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)V", at = @At("RETURN"), require = 0, remap = false)
    private void zzRules$constructor(Level level, LivingEntity owner, CallbackInfo ci) {
        if (!zz_rules$constructorLogged) {
            ZZRulesDiagnostics.logInfo("BallLightning constructor(Level, LivingEntity) ACTIVE. entityClass={} ownerClass={} side={}", this.getClass().getName(), ZZRulesDiagnostics.safeClassName(owner), level == null ? "<null-level>" : level.isClientSide() ? "CLIENT" : "SERVER");
            zz_rules$constructorLogged = true;
        }
    }

    @Inject(method = "tick", at = @At("HEAD"), require = 0, remap = false)
    private void zzRules$tickHead(CallbackInfo ci) {
        if (!zz_rules$tickLogged) {
            ZZRulesDiagnostics.logInfo("BallLightning.tick HEAD ACTIVE. entityClass={}", this.getClass().getName());
            zz_rules$tickLogged = true;
        }
    }

    @Inject(method = "getSpeed", at = @At("RETURN"), cancellable = true, require = 0, remap = false)
    private void zzRules$getSpeedReturn(CallbackInfoReturnable<Float> cir) {
        Float original = cir.getReturnValue();
        if (!zz_rules$speedLogged) {
            ZZRulesDiagnostics.logInfo("BallLightning.getSpeed RETURN ACTIVE. originalReturn={} forcedReturn=1.5", original);
            zz_rules$speedLogged = true;
        }
        cir.setReturnValue(1.5F);
    }

    @ModifyConstant(method = "onHitBlock", constant = @Constant(intValue = 6), require = 0, remap = false)
    private int zzRules$bounceLimit(int original) {
        if (!zz_rules$bounceLogged) {
            ZZRulesDiagnostics.logInfo("BallLightning.onHitBlock bounce constant ACTIVE. originalLimit={} patchedLimit=20", original);
            zz_rules$bounceLogged = true;
        }
        return 20;
    }

    @ModifyConstant(method = "tick", constant = @Constant(intValue = 100), require = 0, remap = false)
    private int zzRules$lifetimeLimit(int original) {
        if (!zz_rules$lifetimeLogged) {
            ZZRulesDiagnostics.logInfo("BallLightning.tick lifetime constant ACTIVE. originalLifetime={} patchedLifetime=300", original);
            zz_rules$lifetimeLogged = true;
        }
        return 300;
    }
}
