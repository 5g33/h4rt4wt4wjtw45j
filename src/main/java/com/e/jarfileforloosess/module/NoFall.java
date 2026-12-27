package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.UUID;

public class NoFall extends Module {
    public NoFall() {
        super("NoFall", "Prevents fall damage");
    }

    @Override
    public void onTick() {
        ClientPlayerEntity p = mc.player;
        if (p.isOnGround() || p.fallDistance <= 1.0) return;

        IntegratedServer server = mc.getServer();
        if (server != null) {
            // Tek kisilik dunya: sunucudaki oyuncunun dusme mesafesini her tick sifirla
            UUID id = p.getUuid();
            server.execute(() -> {
                ServerPlayerEntity sp = server.getPlayerManager().getPlayer(id);
                if (sp != null) {
                    sp.fallDistance = 0;
                }
            });
        } else if (mc.getNetworkHandler() != null && !p.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            // Sunucuda: "yerdeyim" paketi gonder
            mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.OnGroundOnly(true, p.horizontalCollision));
        }
    }
}
