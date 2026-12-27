package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

/** Elytra ile suzulurken W'ye basili tutunca baktigin yone sabit hizla ucar. */
public class ElytraFly extends Module {
    private static final double SPEED = 1.6; // blok/tick

    public ElytraFly() {
        super("ElytraFly", "While gliding, hold W to fly forward at high speed");
    }

    @Override
    public void onTick() {
        if (freecamOn()) return;

        ClientPlayerEntity p = mc.player;
        if (!isGliding(p) || !mc.options.forwardKey.isPressed()) return;

        Vec3d look = p.getRotationVec(1.0f);
        p.setVelocity(look.multiply(SPEED));
    }

    /** Pose adi Yarn surumune gore degisebildigi icin isimle kontrol edilir. */
    private static boolean isGliding(ClientPlayerEntity p) {
        String pose = p.getPose().name();
        return pose.equals("GLIDING") || pose.equals("FALL_FLYING");
    }
}
