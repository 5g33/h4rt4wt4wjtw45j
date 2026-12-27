package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Freecam: kamerayi oyuncudan ayirir. */
@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow
    protected abstract void setPos(Vec3d pos);

    @Inject(method = "update", at = @At("TAIL"))
    private void jfl$update(CallbackInfo ci) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm == null || !mm.freecam.isEnabled()) return;

        float tickDelta = MinecraftClient.getInstance().getRenderTickCounter().getTickDelta(true);
        Vec3d p = mm.freecam.getCameraPos(tickDelta);
        if (p != null) {
            setPos(p);
        }
    }

    /** Kamera disarida iken oyuncu modeli de gorunsun. */
    @Inject(method = "isThirdPerson", at = @At("HEAD"), cancellable = true)
    private void jfl$isThirdPerson(CallbackInfoReturnable<Boolean> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.freecam.isEnabled() && mm.freecam.getCameraPos(1.0f) != null) {
            cir.setReturnValue(true);
        }
    }
}
