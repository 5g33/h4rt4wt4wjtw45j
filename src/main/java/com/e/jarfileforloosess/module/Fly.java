package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.util.MoveUtil;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class Fly extends Module {
    private static final double HORIZONTAL_SPEED = 0.9; // blok/tick
    private static final double VERTICAL_SPEED = 0.6;

    public Fly() {
        super("Fly", "WASD to move, Space = up, Shift = down");
    }

    @Override
    public void onTick() {
        if (freecamOn()) return;

        ClientPlayerEntity p = mc.player;

        double vy = 0.0;
        if (mc.options.jumpKey.isPressed()) vy += VERTICAL_SPEED;
        if (mc.options.sneakKey.isPressed()) vy -= VERTICAL_SPEED;

        Vec3d h = MoveUtil.horizontal(p, HORIZONTAL_SPEED);
        p.setVelocity(h.x, vy, h.z);
        p.fallDistance = 0;
    }
}
