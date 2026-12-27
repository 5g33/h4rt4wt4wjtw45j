package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

/** Suyun ustunde yuru. Sudan cikmak icin yukari iter, Shift ile suya batarsin. (Cekirdek mantik LivingEntityMixin'de) */
public class Jesus extends Module {
    public Jesus() {
        super("Jesus", "Walk on water (Shift to sink)");
    }

    @Override
    public void onTick() {
        if (freecamOn()) return;

        ClientPlayerEntity p = mc.player;
        if (p.isSneaking() || p.hasVehicle()) return;

        if (p.isTouchingWater()) {
            Vec3d v = p.getVelocity();
            p.setVelocity(v.x, Math.max(v.y, 0.2), v.z);
        }
    }
}
