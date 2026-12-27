package com.e.jarfileforloosess.module;

import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;

import java.util.UUID;

/**
 * Sol tik basili tutarken baktigin blogu aninda kirar.
 * Tek kisilik dunyada (integrated server) calisir.
 */
public class FastBreak extends Module {
    public FastBreak() {
        super("FastBreak", "Instantly breaks the block you are looking at (singleplayer)");
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null || !mc.options.attackKey.isPressed()) return;

        IntegratedServer server = mc.getServer();
        if (server == null) return;

        HitResult hit = mc.crosshairTarget;
        if (!(hit instanceof BlockHitResult bhr) || hit.getType() != HitResult.Type.BLOCK) return;

        BlockPos pos = bhr.getBlockPos();
        var state = mc.world.getBlockState(pos);
        if (state.isAir() || state.getHardness(mc.world, pos) < 0) return; // bedrock vb. kirilmaz

        UUID id = mc.player.getUuid();
        server.execute(() -> {
            ServerPlayerEntity sp = server.getPlayerManager().getPlayer(id);
            if (sp != null) {
                sp.interactionManager.tryBreakBlock(pos);
            }
        });
    }
}
