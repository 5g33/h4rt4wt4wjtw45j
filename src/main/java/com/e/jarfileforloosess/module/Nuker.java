package com.e.jarfileforloosess.module;

import net.minecraft.block.BlockState;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Etrafindaki 5x5'lik kare alani (ayak seviyesinden 3 blok yukariya kadar) kazar.
 * Ayagin altindaki bloklara dokunmaz. Tek kisilik dunyada (integrated server) calisir.
 */
public class Nuker extends Module {
    private static final int RADIUS = 2;    // 2 -> 5x5 kare
    private static final int HEIGHT = 3;    // ayak seviyesi + 2 blok yukari
    private static final int PER_TICK = 6;  // tick basina en fazla kirilan blok

    public Nuker() {
        super("Nuker", "Digs a 5x5 square around you (singleplayer)");
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null) return;

        IntegratedServer server = mc.getServer();
        if (server == null) return;

        BlockPos base = mc.player.getBlockPos();
        List<BlockPos> targets = new ArrayList<>();

        search:
        for (int dy = 0; dy < HEIGHT; dy++) {
            for (int dx = -RADIUS; dx <= RADIUS; dx++) {
                for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                    BlockPos pos = base.add(dx, dy, dz);
                    BlockState state = mc.world.getBlockState(pos);
                    if (state.isAir() || !state.getFluidState().isEmpty()) continue;
                    if (state.getHardness(mc.world, pos) < 0) continue; // bedrock vb.
                    targets.add(pos);
                    if (targets.size() >= PER_TICK) break search;
                }
            }
        }
        if (targets.isEmpty()) return;

        UUID id = mc.player.getUuid();
        server.execute(() -> {
            ServerPlayerEntity sp = server.getPlayerManager().getPlayer(id);
            if (sp == null) return;
            for (BlockPos pos : targets) {
                sp.interactionManager.tryBreakBlock(pos);
            }
        });
    }
}
