package com.e.jarfileforloosess.module;

/** Her 10 saniyede bir: ileri, geri ve ziplama. */
public class AntiAFK extends Module {
    private static final int INTERVAL_TICKS = 200; // 10 saniye

    private int idle;
    private int phase = -1; // -1 = bekliyor, >=0 hareket suruyor

    public AntiAFK() {
        super("AntiAFK", "Every 10 seconds: forward, back and a jump");
    }

    @Override
    protected void onEnable() {
        idle = 0;
        phase = -1;
    }

    @Override
    protected void onDisable() {
        releaseKeys();
        phase = -1;
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null) return;

        if (phase < 0) {
            if (++idle >= INTERVAL_TICKS) {
                idle = 0;
                phase = 0;
            }
            return;
        }

        if (phase == 0) {
            mc.options.forwardKey.setPressed(true);
            mc.options.jumpKey.setPressed(true);
        } else if (phase == 6) {
            mc.options.forwardKey.setPressed(false);
            mc.options.backKey.setPressed(true);
        } else if (phase == 12) {
            releaseKeys();
            phase = -1;
            return;
        }
        phase++;
    }

    private void releaseKeys() {
        mc.options.forwardKey.setPressed(false);
        mc.options.backKey.setPressed(false);
        mc.options.jumpKey.setPressed(false);
    }
}
