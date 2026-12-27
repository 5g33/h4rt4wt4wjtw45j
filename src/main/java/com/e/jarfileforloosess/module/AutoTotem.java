package com.e.jarfileforloosess.module;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotem extends Module {
    private int cooldown;

    public AutoTotem() {
        super("AutoTotem", "Keeps a Totem of Undying in your offhand");
    }

    @Override
    public void onTick() {
        if (mc.currentScreen != null) return;
        if (cooldown > 0) {
            cooldown--;
            return;
        }

        ClientPlayerEntity p = mc.player;
        if (p.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) return;

        // 9-35: envanter, 36-44: hotbar (oyuncu ekran handler'i)
        for (int i = 9; i <= 44; i++) {
            if (p.playerScreenHandler.getSlot(i).getStack().isOf(Items.TOTEM_OF_UNDYING)) {
                // button 40 = offhand ile takas
                mc.interactionManager.clickSlot(p.playerScreenHandler.syncId, i, 40, SlotActionType.SWAP, p);
                cooldown = 4;
                return;
            }
        }
    }
}
