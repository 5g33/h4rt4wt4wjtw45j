package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.util.MoveUtil;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class Speed extends Module {
    private static final double SPEED = 0.45; // blok/tick (normal kosu ~0.28)

    public Speed() {
        super("Speed", "Increases ground and air movement speed");
    }

    @Override
    public void onTick() {
        if (freecamOn()) return;
        if (mc.currentScreen != null) return;
        if (mc.player.isSneaking()) return;

        ClientPlayerEntity p = mc.player;
        Vec3d h = MoveUtil.horizontal(p, SPEED);
        if (h == Vec3d.ZERO) return;

        p.setVelocity(h.x, p.getVelocity().y, h.z);
    }
}
