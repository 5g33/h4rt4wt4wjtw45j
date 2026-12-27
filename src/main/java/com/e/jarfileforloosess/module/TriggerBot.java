package com.e.jarfileforloosess.module;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class TriggerBot extends Module {
    public TriggerBot() {
        super("TriggerBot", "Attacks automatically when your crosshair is on an entity");
    }

    @Override
    public void onTick() {
        trigger();
    }

    /** TbotwithAim de bu metodu kullanir. */
    public void trigger() {
        if (mc.currentScreen != null) return;

        HitResult hit = mc.crosshairTarget;
        if (!(hit instanceof EntityHitResult ehr)) return;
        if (!(ehr.getEntity() instanceof LivingEntity target)) return;
        if (!target.isAlive() || target instanceof ArmorStandEntity) return;

        if (mc.player.getAttackCooldownProgress(0.5f) < 1.0f) return;
        mc.interactionManager.attackEntity(mc.player, target);
        mc.player.swingHand(Hand.MAIN_HAND);
    }
}
