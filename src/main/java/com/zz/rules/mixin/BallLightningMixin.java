package com.zz.rules.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "io.redspace.ironsspellbooks.entity.spells.ball_lightning.BallLightning", remap = false)
public abstract class BallLightningMixin {
    /**
     * Original Iron's value: 0.6F.
     * Target ZZ's Rules value: 1.5F.
     */
    @Inject(method = "getSpeed", at = @At("RETURN"), cancellable = true, require = 0, remap = false)
    private void zzRules$getSpeedReturn(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(1.5F);
    }

    /**
     * Original Iron's onHitBlock removal threshold: bounces >= 6.
     * Target ZZ's Rules threshold: bounces >= 20.
     */
    @ModifyConstant(method = "onHitBlock", constant = @Constant(intValue = 6), require = 0, remap = false)
    private int zzRules$bounceLimit(int original) {
        return 20;
    }

    /**
     * Original Iron's BallLightning.tick lifetime removal threshold: tickCount > 100.
     * Target ZZ's Rules lifetime: tickCount > 300.
     */
    @ModifyConstant(method = "tick", constant = @Constant(intValue = 100), require = 0, remap = false)
    private int zzRules$lifetimeLimit(int original) {
        return 300;
    }
}
