package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * AntiKnockback: hiz paketi islenmeden once oyuncunun hizini saklar,
 * islendikten sonra degismisse eski haline getirir.
 */
@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
    @Unique
    private Vec3d jfl$savedVelocity;

    @Inject(method = "onEntityVelocityUpdate", at = @At("HEAD"))
    private void jfl$velocityHead(EntityVelocityUpdateS2CPacket packet, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        jfl$savedVelocity = mc.player != null ? mc.player.getVelocity() : null;
    }

    @Inject(method = "onEntityVelocityUpdate", at = @At("RETURN"))
    private void jfl$velocityReturn(EntityVelocityUpdateS2CPacket packet, CallbackInfo ci) {
        ModuleManager mm = JarFileForLoosess.modules;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mm != null && mm.antiKnockback.isEnabled() && mc.player != null && jfl$savedVelocity != null) {
            mc.player.setVelocity(jfl$savedVelocity);
        }
        jfl$savedVelocity = null;
    }

    /** Blink: acikken hareket paketleri gonderilmez, tutulur. */
    @Inject(method = "sendPacket", at = @At("HEAD"), cancellable = true)
    private void jfl$sendPacket(Packet<?> packet, CallbackInfo ci) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.blink.shouldHold(packet)) {
            mm.blink.hold(packet);
            ci.cancel();
        }
    }
}
