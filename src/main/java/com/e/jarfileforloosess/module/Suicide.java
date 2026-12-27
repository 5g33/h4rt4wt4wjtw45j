package com.e.jarfileforloosess.module;

/** Acilinca chate /kill yazar, sonra kendini kapatir. */
public class Suicide extends Module {
    public Suicide() {
        super("Suicide", "Types /kill in chat");
    }

    @Override
    protected void onEnable() {
        if (mc.player != null && mc.getNetworkHandler() != null) {
            mc.getNetworkHandler().sendChatCommand("kill");
        }
        setEnabled(false);
    }
}
