package com.zz.rules.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Changes only the explosion/AOE radius returned by FireArrowSpell#getRadius.
 *
 * <p>Original value in Iron's Spells 'n Spellbooks 1.21.1-3.15.4: 3.0F.</p>
 * <p>ZZ's Rules value: 4.0F.</p>
 *
 * <p>The existing getDamage/getSpellPower path remains untouched. This means the
 * user's existing Iron's spell configuration/global pack remains the sole authority
 * for Fire Arrow damage. Projectile lifetime also remains the original 300 ticks.</p>
 */
@Mixin(targets = "io.redspace.ironsspellbooks.spells.fire.FireArrowSpell", remap = false)
public abstract class FireArrowSpellMixin {
    @Inject(method = "getRadius(ILnet/minecraft/world/entity/LivingEntity;)F", at = @At("RETURN"), cancellable = true, require = 1, remap = false)
    private void zzRules$setFireArrowRadius(
            int spellLevel,
            LivingEntity caster,
            CallbackInfoReturnable<Float> cir
    ) {
        cir.setReturnValue(4.0F);
    }
}
