package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.util.MoveUtil;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.Vec3d;

public class BoatFly extends Module {
    private static final double HORIZONTAL_SPEED = 1.0; // blok/tick
    private static final double VERTICAL_SPEED = 0.6;

    private Entity lastBoat;

    public BoatFly() {
        super("BoatFly", "Fly while riding a boat: WASD, Space = up, Shift = down");
    }

    @Override
    protected void onDisable() {
        releaseBoat();
    }

    @Override
    public void onTick() {
        if (freecamOn()) return;

        Entity vehicle = mc.player.getVehicle();
        if (vehicle == null || !isBoat(vehicle)) {
            releaseBoat();
            return;
        }

        if (vehicle != lastBoat) {
            releaseBoat();
            lastBoat = vehicle;
        }

        vehicle.setNoGravity(true);
        vehicle.setYaw(mc.player.getYaw());

        double vy = 0.0;
        if (mc.options.jumpKey.isPressed()) vy += VERTICAL_SPEED;
        if (mc.options.sneakKey.isPressed()) vy -= VERTICAL_SPEED;

        Vec3d h = MoveUtil.horizontal(mc.player, HORIZONTAL_SPEED);
        vehicle.setVelocity(h.x, vy, h.z);
    }

    private static boolean isBoat(Entity e) {
        String path = Registries.ENTITY_TYPE.getId(e.getType()).getPath();
        return path.endsWith("boat") || path.endsWith("raft");
    }

    private void releaseBoat() {
        if (lastBoat != null) {
            lastBoat.setNoGravity(false);
            lastBoat = null;
        }
    }
}
