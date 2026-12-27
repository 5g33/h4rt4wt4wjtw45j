package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class Fullbright extends Module {
    private boolean added;

    public Fullbright() {
        super("Fullbright", "Everything is fully lit (client-side night vision)");
    }

    @Override
    protected void onDisable() {
        if (added && mc.player != null) {
            mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
        }
        added = false;
    }

    @Override
    public void onTick() {
        ClientPlayerEntity p = mc.player;
        StatusEffectInstance current = p.getStatusEffect(StatusEffects.NIGHT_VISION);
        if (current == null || current.getDuration() < 400) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 1200, 0, false, false, false));
            added = true;
        }
    }
}
