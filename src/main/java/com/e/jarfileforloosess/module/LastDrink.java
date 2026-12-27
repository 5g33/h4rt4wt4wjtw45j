package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

/** Client tarafli Nausea efekti: ekran sarsilir, bas doner. */
public class LastDrink extends Module {
    private boolean added;

    public LastDrink() {
        super("LastDrink", "Nausea effect: your head spins like after a last drink");
    }

    @Override
    protected void onDisable() {
        if (added && mc.player != null) {
            mc.player.removeStatusEffect(StatusEffects.NAUSEA);
        }
        added = false;
    }

    @Override
    public void onTick() {
        ClientPlayerEntity p = mc.player;
        StatusEffectInstance current = p.getStatusEffect(StatusEffects.NAUSEA);
        if (current == null || current.getDuration() < 400) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 1200, 0, false, false, false));
            added = true;
        }
    }
}
