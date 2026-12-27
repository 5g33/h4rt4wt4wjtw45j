package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Blink: acikken hareket paketleri gonderilmez, tutulur. */
@Mixin(ClientCommonNetworkHandler.class)
public abstract class ClientCommonNetworkHandlerMixin {
    @Inject(method = "sendPacket", at = @At("HEAD"), cancellable = true)
    private void jfl$sendPacket(Packet<?> packet, CallbackInfo ci) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.blink.shouldHold(packet)) {
            mm.blink.hold(packet);
            ci.cancel();
        }
    }
}
