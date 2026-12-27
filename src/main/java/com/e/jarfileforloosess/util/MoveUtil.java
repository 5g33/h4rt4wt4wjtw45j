package com.e.jarfileforloosess.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.Vec3d;

public final class MoveUtil {
    private MoveUtil() {}

    /** WASD tuslarina gore, bakilan yone gore yatay hiz vektoru (blok/tick). */
    public static Vec3d horizontal(ClientPlayerEntity p, double speed) {
        GameOptions o = MinecraftClient.getInstance().options;
        double forward = (o.forwardKey.isPressed() ? 1 : 0) - (o.backKey.isPressed() ? 1 : 0);
        double strafe = (o.leftKey.isPressed() ? 1 : 0) - (o.rightKey.isPressed() ? 1 : 0);
        if (forward == 0 && strafe == 0) {
            return Vec3d.ZERO;
        }
        double len = Math.sqrt(forward * forward + strafe * strafe);
        forward /= len;
        strafe /= len;

        double yaw = Math.toRadians(p.getYaw());
        double sin = Math.sin(yaw);
        double cos = Math.cos(yaw);

        double x = (-sin * forward + cos * strafe) * speed;
        double z = (cos * forward + sin * strafe) * speed;
        return new Vec3d(x, 0.0, z);
    }
}
