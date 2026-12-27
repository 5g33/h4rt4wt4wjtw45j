package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    /** NoFall: yerel oyuncu icin dusme hasari hic uygulanmaz (tek kisilik dunyada sunucu tarafi dahil). */
    @Inject(method = "handleFallDamage", at = @At("HEAD"), cancellable = true)
    private void jfl$noFall(CallbackInfoReturnable<Boolean> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm == null || !mm.noFall.isEnabled()) return;

        MinecraftClient mc = MinecraftClient.getInstance();
        LivingEntity self = (LivingEntity) (Object) this;
        if (mc.player != null && self.getUuid().equals(mc.player.getUuid())) {
            cir.setReturnValue(false);
        }
    }

    /** Jesus: yerel oyuncu suyun ustunde yuruyebilir (Shift ile suya batarsin). */
    @Inject(method = "canWalkOnFluid", at = @At("HEAD"), cancellable = true)
    private void jfl$jesus(FluidState state, CallbackInfoReturnable<Boolean> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm == null || !mm.jesus.isEnabled() || !state.isIn(FluidTags.WATER)) return;

        LivingEntity self = (LivingEntity) (Object) this;
        if (self == MinecraftClient.getInstance().player) {
            cir.setReturnValue(true);
        }
    }
}
