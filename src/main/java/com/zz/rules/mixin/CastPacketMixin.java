package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "io.redspace.ironsspellbooks.network.casting.CastPacket", remap = false)
public abstract class CastPacketMixin {
    @Inject(method = "handle", at = @At("HEAD"), require = 0, remap = false)
    private static void zzRules$handleHead(@Coerce Object packet, @Coerce Object context, CallbackInfo ci) {
        ZZRulesDiagnostics.logInfo("CastPacket.handle HEAD ACTIVE. packetClass={} contextClass={}", ZZRulesDiagnostics.safeClassName(packet), ZZRulesDiagnostics.safeClassName(context));
    }
}
