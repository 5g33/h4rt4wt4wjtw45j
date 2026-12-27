package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class Spider extends Module {
    private static final double CLIMB_SPEED = 0.2;

    public Spider() {
        super("Spider", "Climb walls by walking into them");
    }

    @Override
    public void onTick() {
        if (freecamOn()) return;

        ClientPlayerEntity p = mc.player;
        boolean moving = mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
                || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed();

        if (p.horizontalCollision && moving) {
            Vec3d v = p.getVelocity();
            p.setVelocity(v.x, CLIMB_SPEED, v.z);
        }
    }
}
