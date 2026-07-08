package com.zz.rules.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "io.redspace.ironsspellbooks.entity.spells.ball_lightning.BallLightningRenderer", remap = false)
public abstract class BallLightningRendererMixin {
    /**
     * Original renderer starts late-life visual scale animation at tickCount > 90.
     * Because ZZ's Rules extends lifetime from 100 to 300 ticks, retime this to > 290.
     */
    @ModifyConstant(
            method = "render(Lio/redspace/ironsspellbooks/entity/spells/ball_lightning/BallLightning;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            constant = @Constant(intValue = 90),
            require = 0,
            remap = false
    )
    private int zzRules$retimeLateLifeStart(int original) {
        return 290;
    }

    /**
     * Original growth calculation uses (tickCount + partialTick - 95.0F) * 0.4F.
     * Retime the offset to 295.0F so late-life scaling stays near the final 10 ticks.
     */
    @ModifyConstant(
            method = "render(Lio/redspace/ironsspellbooks/entity/spells/ball_lightning/BallLightning;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
            constant = @Constant(floatValue = 95.0F),
            require = 0,
            remap = false
    )
    private float zzRules$retimeLateLifeOffset(float original) {
        return 295.0F;
    }
}
