package com.e.jarfileforloosess.module;

/**
 * Eski KillAura'nin yeni hali: AimAssist ve TriggerBot'un kodunu birlikte calistirir.
 * Nisan hedefe dogru kayar, ceper hedefin uzerine gelince vurur.
 */
public class TbotwithAim extends Module {
    private final AimAssist aimAssist;
    private final TriggerBot triggerBot;

    public TbotwithAim(AimAssist aimAssist, TriggerBot triggerBot) {
        super("TbotwithAim", "TriggerBot + AimAssist combined");
        this.aimAssist = aimAssist;
        this.triggerBot = triggerBot;
    }

    @Override
    public void onTick() {
        aimAssist.aim();
        triggerBot.trigger();
    }
}
