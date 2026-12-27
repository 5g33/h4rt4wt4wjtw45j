package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** ESP: canli varliklar "glowing" gibi cizilir (duvar arkasindan da gorunur). */
@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void jfl$isGlowing(CallbackInfoReturnable<Boolean> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm == null || !mm.esp.isEnabled()) return;

        Entity self = (Entity) (Object) this;
        if (!self.getWorld().isClient()) return;
        if (!(self instanceof LivingEntity)) return;
        if (self == MinecraftClient.getInstance().player) return;

        cir.setReturnValue(true);
    }
}
