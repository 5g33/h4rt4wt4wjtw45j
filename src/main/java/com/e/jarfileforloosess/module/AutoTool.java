package com.e.jarfileforloosess.module;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

/** Blok kazarken hotbar'daki en hizli aleti otomatik secer. */
public class AutoTool extends Module {
    public AutoTool() {
        super("AutoTool", "Selects the fastest hotbar tool for the block you mine");
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null || !mc.options.attackKey.isPressed()) return;

        HitResult hit = mc.crosshairTarget;
        if (!(hit instanceof BlockHitResult bhr) || hit.getType() != HitResult.Type.BLOCK) return;

        BlockState state = mc.world.getBlockState(bhr.getBlockPos());
        if (state.isAir()) return;

        PlayerInventory inv = mc.player.getInventory();
        int best = inv.selectedSlot;
        float bestSpeed = inv.getStack(best).getMiningSpeedMultiplier(state);

        for (int i = 0; i < 9; i++) {
            float speed = inv.getStack(i).getMiningSpeedMultiplier(state);
            if (speed > bestSpeed) {
                bestSpeed = speed;
                best = i;
            }
        }
        inv.selectedSlot = best;
    }
}
