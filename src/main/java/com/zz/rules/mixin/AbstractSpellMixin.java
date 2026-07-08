package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "io.redspace.ironsspellbooks.api.spells.AbstractSpell", remap = false)
public abstract class AbstractSpellMixin {
    @Inject(
            method = "attemptInitiateCast(Lnet/minecraft/world/item/ItemStack;ILnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Lio/redspace/ironsspellbooks/api/spells/CastSource;ZLjava/lang/String;)Z",
            at = @At("HEAD"),
            require = 0,
            remap = false
    )
    private void zzRules$attemptInitiateCastHead(ItemStack stack, int spellLevel, Level level, Player player, @Coerce Object castSource, boolean triggerCooldown, String castingEquipmentSlot, CallbackInfoReturnable<Boolean> cir) {
        String extra = "spellLevel=" + spellLevel
                + " itemKey=" + ZZRulesDiagnostics.safeItemKey(stack)
                + " castSource=" + castSource
                + " triggerCooldown=" + triggerCooldown
                + " castingEquipmentSlot=" + castingEquipmentSlot
                + " side=" + (level == null ? "<null-level>" : level.isClientSide() ? "CLIENT" : "SERVER")
                + " player=" + (player == null ? "<null-player>" : player.getGameProfile().getName());
        ZZRulesDiagnostics.traceSpellObject("AbstractSpell.attemptInitiateCast HEAD", this, extra);
    }

    @Inject(
            method = "attemptInitiateCast(Lnet/minecraft/world/item/ItemStack;ILnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Lio/redspace/ironsspellbooks/api/spells/CastSource;ZLjava/lang/String;)Z",
            at = @At("RETURN"),
            require = 0,
            remap = false
    )
    private void zzRules$attemptInitiateCastReturn(ItemStack stack, int spellLevel, Level level, Player player, @Coerce Object castSource, boolean triggerCooldown, String castingEquipmentSlot, CallbackInfoReturnable<Boolean> cir) {
        ZZRulesDiagnostics.traceSpellObject("AbstractSpell.attemptInitiateCast RETURN", this, "result=" + cir.getReturnValue() + " spellLevel=" + spellLevel + " castSource=" + castSource);
    }

    @Inject(
            method = "castSpell(Lnet/minecraft/world/level/Level;ILnet/minecraft/server/level/ServerPlayer;Lio/redspace/ironsspellbooks/api/spells/CastSource;Z)V",
            at = @At("HEAD"),
            require = 0,
            remap = false
    )
    private void zzRules$castSpellHead(Level level, int spellLevel, ServerPlayer player, @Coerce Object castSource, boolean triggerCooldown, CallbackInfo ci) {
        String extra = "spellLevel=" + spellLevel
                + " castSource=" + castSource
                + " triggerCooldown=" + triggerCooldown
                + " side=" + (level == null ? "<null-level>" : level.isClientSide() ? "CLIENT" : "SERVER")
                + " player=" + (player == null ? "<null-player>" : player.getGameProfile().getName());
        ZZRulesDiagnostics.traceSpellObject("AbstractSpell.castSpell HEAD", this, extra);
    }

    @Inject(
            method = "castSpell(Lnet/minecraft/world/level/Level;ILnet/minecraft/server/level/ServerPlayer;Lio/redspace/ironsspellbooks/api/spells/CastSource;Z)V",
            at = @At("RETURN"),
            require = 0,
            remap = false
    )
    private void zzRules$castSpellReturn(Level level, int spellLevel, ServerPlayer player, @Coerce Object castSource, boolean triggerCooldown, CallbackInfo ci) {
        ZZRulesDiagnostics.traceSpellObject("AbstractSpell.castSpell RETURN", this, "spellLevel=" + spellLevel + " castSource=" + castSource);
    }

    @Inject(
            method = "onCast(Lnet/minecraft/world/level/Level;ILnet/minecraft/world/entity/LivingEntity;Lio/redspace/ironsspellbooks/api/spells/CastSource;Lio/redspace/ironsspellbooks/api/magic/MagicData;)V",
            at = @At("HEAD"),
            require = 0,
            remap = false
    )
    private void zzRules$abstractOnCastHead(Level level, int spellLevel, LivingEntity caster, @Coerce Object castSource, @Coerce Object magicData, CallbackInfo ci) {
        String extra = "spellLevel=" + spellLevel
                + " castSource=" + castSource
                + " magicDataClass=" + ZZRulesDiagnostics.safeClassName(magicData)
                + " casterClass=" + ZZRulesDiagnostics.safeClassName(caster)
                + " side=" + (level == null ? "<null-level>" : level.isClientSide() ? "CLIENT" : "SERVER");
        ZZRulesDiagnostics.traceSpellObject("AbstractSpell.onCast HEAD", this, extra);
    }
}
