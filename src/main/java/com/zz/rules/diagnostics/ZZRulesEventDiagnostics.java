package com.zz.rules.diagnostics;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.util.Locale;

public final class ZZRulesEventDiagnostics {
    @SubscribeEvent
    public void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        ItemStack stack = event.getItemStack();
        Player player = event.getEntity();
        if (stack == null || stack.isEmpty()) {
            return;
        }
        String itemKey = ZZRulesDiagnostics.safeItemKey(stack);
        String itemClass = ZZRulesDiagnostics.safeClassName(stack.getItem());
        String combined = (itemKey + " " + itemClass).toLowerCase(Locale.ROOT);
        if (!combined.contains("irons_spellbooks") && !combined.contains("ironsspellbooks") && !combined.contains("scroll") && !combined.contains("spellbook")) {
            return;
        }
        String spellId = ZZRulesDiagnostics.readSpellIdFromScrollStack(stack);
        String level = ZZRulesDiagnostics.readLevelFromScrollStack(stack);
        ZZRulesDiagnostics.logInfo("RightClickItem observed itemKey={} itemClass={} spellId={} level={} hand={} side={}", itemKey, itemClass, spellId, level, event.getHand(), player.level().isClientSide() ? "CLIENT" : "SERVER");
        if (ZZRulesDiagnostics.isBallLightningId(spellId)) {
            ZZRulesDiagnostics.tell(player, "检测到右键使用闪电球相关物品：spellId=" + spellId + " level=" + level);
        }
    }

    @SubscribeEvent
    public void onEntityJoinLevel(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity == null) {
            return;
        }
        ZZRulesDiagnostics.traceEntity("EntityJoinLevelEvent", entity);
    }
}
