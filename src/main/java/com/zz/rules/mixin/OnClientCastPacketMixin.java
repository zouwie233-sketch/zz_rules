package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "io.redspace.ironsspellbooks.network.casting.OnClientCastPacket", remap = false)
public abstract class OnClientCastPacketMixin {
    @Inject(method = "handle", at = @At("HEAD"), require = 0, remap = false)
    private static void zzRules$handleHead(@Coerce Object packet, @Coerce Object context, CallbackInfo ci) {
        Object spellId = ZZRulesDiagnostics.readField(packet, "spellId");
        Object level = ZZRulesDiagnostics.readField(packet, "level");
        Object castSource = ZZRulesDiagnostics.readField(packet, "castSource");
        ZZRulesDiagnostics.logInfo("OnClientCastPacket.handle HEAD ACTIVE. spellId={} level={} castSource={} packetClass={} contextClass={}", spellId, level, castSource, ZZRulesDiagnostics.safeClassName(packet), ZZRulesDiagnostics.safeClassName(context));
    }
}
