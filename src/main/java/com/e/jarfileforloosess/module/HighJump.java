package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class HighJump extends Module {
    private static final double JUMP_VELOCITY = 0.8; // normal ziplama 0.42

    public HighJump() {
        super("HighJump", "Jump much higher");
    }

    @Override
    public void onTick() {
        if (freecamOn() || mc.currentScreen != null) return;

        ClientPlayerEntity p = mc.player;
        if (p.isOnGround() && mc.options.jumpKey.isPressed()) {
            Vec3d v = p.getVelocity();
            p.setVelocity(v.x, JUMP_VELOCITY, v.z);
        }
    }
}
