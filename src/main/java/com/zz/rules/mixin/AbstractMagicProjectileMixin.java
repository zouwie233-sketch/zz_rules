package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "io.redspace.ironsspellbooks.entity.spells.AbstractMagicProjectile", remap = false)
public abstract class AbstractMagicProjectileMixin {
    @Unique private static boolean zz_rules$shootLogged = false;
    @Unique private static boolean zz_rules$fallbackLogged = false;

    @Inject(method = "shoot(Lnet/minecraft/world/phys/Vec3;)V", at = @At("HEAD"), require = 0, remap = false)
    private void zzRules$shootHead(Vec3 lookAngle, CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (ZZRulesDiagnostics.isBallLightningObject(self)) {
            ZZRulesDiagnostics.logInfo("AbstractMagicProjectile.shoot HEAD observed BallLightning instance. lookAngle={} entityClass={} type={}", lookAngle, self.getClass().getName(), ZZRulesDiagnostics.safeEntityType(self));
            zz_rules$shootLogged = true;
        }
    }

    @Inject(method = "tick", at = @At("TAIL"), require = 0, remap = false)
    private void zzRules$tickTail(CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (!ZZRulesDiagnostics.isBallLightningObject(self)) {
            return;
        }
        Vec3 motion = self.getDeltaMovement();
        if (motion.lengthSqr() > 1.0E-6D) {
            Vec3 forced = motion.normalize().scale(1.5D);
            self.setDeltaMovement(forced);
            if (!zz_rules$fallbackLogged) {
                ZZRulesDiagnostics.logInfo("AbstractMagicProjectile fallback speed controller ACTIVE. oldMotion={} forcedMotion={} entityClass={}", motion, forced, self.getClass().getName());
                zz_rules$fallbackLogged = true;
            }
        }
    }
}
