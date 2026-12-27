package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.util.CombatUtil;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AimAssist extends Module {
    private static final double RANGE = 5.0;
    private static final double FOV = 100.0;      // derece
    private static final float SMOOTHING = 0.18f; // 0..1, kucuk = yavas

    public AimAssist() {
        super("AimAssist", "Smoothly pulls your aim toward the closest target");
    }

    @Override
    public void onTick() {
        aim();
    }

    /** TbotwithAim de bu metodu kullanir. */
    public void aim() {
        if (mc.currentScreen != null) return;

        ClientPlayerEntity p = mc.player;
        Vec3d eye = p.getEyePos();

        boolean found = false;
        double bestAngle = FOV / 2.0;
        float bestDYaw = 0f;
        float bestDPitch = 0f;

        for (Entity e : mc.world.getEntities()) {
            if (!CombatUtil.isValidTarget(mc, e) || p.distanceTo(e) > RANGE) continue;

            float[] r = CombatUtil.rotationsTo(eye, CombatUtil.aimPoint(e));
            float dYaw = MathHelper.wrapDegrees(r[0] - p.getYaw());
            float dPitch = r[1] - p.getPitch();
            double angle = Math.hypot(dYaw, dPitch);

            if (angle < bestAngle) {
                found = true;
                bestAngle = angle;
                bestDYaw = dYaw;
                bestDPitch = dPitch;
            }
        }

        if (!found) return;

        p.setYaw(p.getYaw() + bestDYaw * SMOOTHING);
        p.setPitch(MathHelper.clamp(p.getPitch() + bestDPitch * SMOOTHING, -90.0f, 90.0f));
    }
}
