package com.e.jarfileforloosess.module;

import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class Freecam extends Module {
    private static final double SPEED = 0.9; // blok/tick

    /** Oyuncunun hareket girdisini susturmak icin kullanilan bos girdi. */
    private final Input blank = new Input();
    private Input savedInput;

    private ClientPlayerEntity lastPlayer;
    private Vec3d pos;
    private Vec3d prevPos;

    public Freecam() {
        super("Freecam", "Detach the camera. WASD / Space / Shift to fly around");
    }

    @Override
    protected void onEnable() {
        lastPlayer = null;
    }

    @Override
    protected void onDisable() {
        if (mc.player != null && savedInput != null && mc.player.input == blank) {
            mc.player.input = savedInput;
        }
        savedInput = null;
        pos = null;
        prevPos = null;
        lastPlayer = null;
    }

    @Override
    public void onTick() {
        ClientPlayerEntity p = mc.player;

        if (p != lastPlayer || pos == null) {
            lastPlayer = p;
            pos = p.getEyePos();
            prevPos = pos;
            savedInput = null;
        }

        // Gercek oyuncu yerinde dursun
        if (p.input != blank) {
            savedInput = p.input;
            p.input = blank;
        }

        prevPos = pos;
        if (mc.currentScreen != null) return;

        double f = (mc.options.forwardKey.isPressed() ? 1 : 0) - (mc.options.backKey.isPressed() ? 1 : 0);
        double s = (mc.options.leftKey.isPressed() ? 1 : 0) - (mc.options.rightKey.isPressed() ? 1 : 0);
        double v = (mc.options.jumpKey.isPressed() ? 1 : 0) - (mc.options.sneakKey.isPressed() ? 1 : 0);

        double yaw = Math.toRadians(p.getYaw());
        Vec3d look = p.getRotationVec(1.0f);
        Vec3d left = new Vec3d(Math.cos(yaw), 0.0, Math.sin(yaw));

        Vec3d move = look.multiply(f).add(left.multiply(s)).add(0.0, v, 0.0);
        if (move.lengthSquared() > 1.0E-6) {
            move = move.normalize().multiply(SPEED);
            pos = pos.add(move);
        }
    }

    /** Kamera mixin'i tarafindan kullanilir; modul kapaliysa/hazir degilse null. */
    public Vec3d getCameraPos(float tickDelta) {
        if (!isEnabled() || pos == null || prevPos == null) return null;
        return prevPos.lerp(pos, tickDelta);
    }
}
