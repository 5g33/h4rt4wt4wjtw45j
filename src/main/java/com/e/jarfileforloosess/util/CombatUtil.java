package com.e.jarfileforloosess.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.util.math.Vec3d;

public final class CombatUtil {
    private CombatUtil() {}

    public static boolean isValidTarget(MinecraftClient mc, Entity e) {
        return e instanceof LivingEntity le
                && e != mc.player
                && le.isAlive()
                && !le.isSpectator()
                && !(e instanceof ArmorStandEntity);
    }

    public static LivingEntity nearest(MinecraftClient mc, double range) {
        LivingEntity best = null;
        double bestDist = Double.MAX_VALUE;
        for (Entity e : mc.world.getEntities()) {
            if (!isValidTarget(mc, e)) continue;
            double d = mc.player.distanceTo(e);
            if (d > range || d >= bestDist) continue;
            best = (LivingEntity) e;
            bestDist = d;
        }
        return best;
    }

    public static Vec3d aimPoint(Entity e) {
        return e.getBoundingBox().getCenter();
    }

    /** {yaw, pitch} dondurur. */
    public static float[] rotationsTo(Vec3d from, Vec3d to) {
        double dx = to.x - from.x;
        double dy = to.y - from.y;
        double dz = to.z - from.z;
        float yaw = (float) Math.toDegrees(Math.atan2(dz, dx)) - 90.0f;
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
        return new float[]{yaw, pitch};
    }

    public static void faceEntity(MinecraftClient mc, Entity e) {
        float[] r = rotationsTo(mc.player.getEyePos(), aimPoint(e));
        mc.player.setYaw(r[0]);
        mc.player.setPitch(r[1]);
    }
}
