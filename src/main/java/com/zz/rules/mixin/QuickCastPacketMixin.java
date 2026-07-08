package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "io.redspace.ironsspellbooks.network.casting.QuickCastPacket", remap = false)
public abstract class QuickCastPacketMixin {
    @Inject(method = "handle", at = @At("HEAD"), require = 0, remap = false)
    private static void zzRules$handleHead(@Coerce Object packet, @Coerce Object context, CallbackInfo ci) {
        Object slot = ZZRulesDiagnostics.readField(packet, "slot");
        ZZRulesDiagnostics.logInfo("QuickCastPacket.handle HEAD ACTIVE. packetClass={} slot={} contextClass={}", ZZRulesDiagnostics.safeClassName(packet), slot, ZZRulesDiagnostics.safeClassName(context));
    }
}
