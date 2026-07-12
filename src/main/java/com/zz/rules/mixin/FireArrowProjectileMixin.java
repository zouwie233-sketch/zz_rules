package com.zz.rules.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Changes only the launch speed of Iron's Spells 'n Spellbooks Fire Arrow projectile.
 *
 * <p>Original value in Iron's Spells 'n Spellbooks 1.21.1-3.15.4: 2.0F.</p>
 * <p>ZZ's Rules value: 2.2F.</p>
 *
 * <p>This mixin intentionally does not touch projectile damage, explosion radius,
 * lifetime, gravity, collision, particles, or any spell configuration multiplier.</p>
 */
@Mixin(targets = "io.redspace.ironsspellbooks.entity.spells.fire_arrow.FireArrowProjectile", remap = false)
public abstract class FireArrowProjectileMixin {
    @Inject(method = "getSpeed()F", at = @At("RETURN"), cancellable = true, require = 1, remap = false)
    private void zzRules$setFireArrowSpeed(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(2.2F);
    }
}
