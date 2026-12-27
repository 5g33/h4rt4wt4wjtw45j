package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.util.CombatUtil;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;

/**
 * Kamerani ve karakterini cevirmeden yakindaki hedeflere vurur.
 * Arkan donukken de vurursun. Sunucuya vurus aninda kisa bir "hedefe bak"
 * paketi gider (knockback dogru yone gitsin diye), hemen ardindan gercek yon geri gonderilir.
 */
public class KillAura extends Module {
    private static final double RANGE = 4.2;

    public KillAura() {
        super("KillAura", "Hits nearby targets without turning your view");
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null) return;

        ClientPlayerEntity p = mc.player;
        LivingEntity target = CombatUtil.nearest(mc, RANGE);
        if (target == null) return;
        if (p.getAttackCooldownProgress(0.5f) < 1.0f) return;

        ClientPlayNetworkHandler handler = mc.getNetworkHandler();
        if (handler == null) return;

        float[] rot = CombatUtil.rotationsTo(p.getEyePos(), CombatUtil.aimPoint(target));

        // sunucuya sadece vurus icin hedefe bakiyormus gibi goster
        handler.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(rot[0], rot[1], p.isOnGround(), p.horizontalCollision));
        mc.interactionManager.attackEntity(p, target);
        p.swingHand(Hand.MAIN_HAND);
        // gercek bakis yonune geri don
        handler.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(p.getYaw(), p.getPitch(), p.isOnGround(), p.horizontalCollision));
    }
}
