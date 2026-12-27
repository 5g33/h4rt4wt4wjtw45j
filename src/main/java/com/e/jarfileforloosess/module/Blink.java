package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

import java.util.ArrayList;
import java.util.List;

/**
 * Hareket paketlerini tutar; kapatinca hepsi bir anda gider (sunucuya gore isinlanirsin).
 * Paketleri tutan kisim mixin/ClientPlayNetworkHandlerMixin icinde.
 */
public class Blink extends Module {
    private final List<Packet<?>> queue = new ArrayList<>();
    private boolean flushing;
    private ClientPlayerEntity lastPlayer;

    public Blink() {
        super("Blink", "Holds your movement; turn off to jump to where you are");
    }

    public boolean shouldHold(Packet<?> packet) {
        return isEnabled() && !flushing && packet instanceof PlayerMoveC2SPacket;
    }

    public void hold(Packet<?> packet) {
        queue.add(packet);
    }

    @Override
    protected void onEnable() {
        queue.clear();
        lastPlayer = mc.player;
    }

    @Override
    protected void onDisable() {
        flush();
    }

    @Override
    public void onTick() {
        // baska dunyaya gecildiyse eski paketleri at
        if (mc.player != lastPlayer) {
            queue.clear();
            lastPlayer = mc.player;
        }
    }

    private void flush() {
        ClientPlayNetworkHandler handler = mc.getNetworkHandler();
        flushing = true;
        try {
            if (handler != null && mc.player == lastPlayer) {
                for (Packet<?> packet : queue) {
                    handler.sendPacket(packet);
                }
            }
        } finally {
            flushing = false;
            queue.clear();
        }
    }
}
