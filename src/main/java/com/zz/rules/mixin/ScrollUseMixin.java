package com.zz.rules.mixin;

import com.zz.rules.diagnostics.ZZRulesDiagnostics;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "io.redspace.ironsspellbooks.item.Scroll", remap = false)
public abstract class ScrollUseMixin {
    @Inject(method = "use(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResultHolder;", at = @At("HEAD"), require = 0, remap = false)
    private void zzRules$scrollUseHead(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        ItemStack stack = player.getItemInHand(hand);
        String spellId = ZZRulesDiagnostics.readSpellIdFromScrollStack(stack);
        String spellLevel = ZZRulesDiagnostics.readLevelFromScrollStack(stack);
        ZZRulesDiagnostics.logInfo("Scroll.use HEAD ACTIVE. itemKey={} spellId={} level={} side={} player={}", ZZRulesDiagnostics.safeItemKey(stack), spellId, spellLevel, level.isClientSide() ? "CLIENT" : "SERVER", player.getGameProfile().getName());
        if (ZZRulesDiagnostics.isBallLightningId(spellId)) {
            ZZRulesDiagnostics.tell(player, "Scroll.use 检测到闪电球：spellId=" + spellId + " level=" + spellLevel + " side=" + (level.isClientSide() ? "CLIENT" : "SERVER"));
        }
    }
}
