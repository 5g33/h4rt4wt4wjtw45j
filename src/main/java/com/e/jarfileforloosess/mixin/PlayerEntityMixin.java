package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import com.e.jarfileforloosess.module.Reach;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Reach ve Criticals: sadece yerel oyuncu icin (tek kisilik dunyada sunucu tarafi dahil). */
@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Unique private double jfl$savedFall;
    @Unique private boolean jfl$savedGround;
    @Unique private boolean jfl$savedSprint;
    @Unique private boolean jfl$critApplied;

    @Unique
    private boolean jfl$isLocalPlayer() {
        MinecraftClient mc = MinecraftClient.getInstance();
        PlayerEntity self = (PlayerEntity) (Object) this;
        return mc.player != null && self.getUuid().equals(mc.player.getUuid());
    }

    @Inject(method = "getEntityInteractionRange", at = @At("HEAD"), cancellable = true)
    private void jfl$entityRange(CallbackInfoReturnable<Double> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.reach.isEnabled() && jfl$isLocalPlayer()) {
            cir.setReturnValue(Reach.RANGE);
        }
    }

    @Inject(method = "getBlockInteractionRange", at = @At("HEAD"), cancellable = true)
    private void jfl$blockRange(CallbackInfoReturnable<Double> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.reach.isEnabled() && jfl$isLocalPlayer()) {
            cir.setReturnValue(Reach.RANGE);
        }
    }

    /** Vurus sirasinda oyuncu "dusuyor" gibi gosterilir: kritik kosullari saglanir. */
    @Inject(method = "attack", at = @At("HEAD"))
    private void jfl$critHead(CallbackInfo ci) {
        jfl$critApplied = false;
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm == null || !mm.criticals.isEnabled() || !jfl$isLocalPlayer()) return;

        PlayerEntity self = (PlayerEntity) (Object) this;
        jfl$savedFall = self.fallDistance;
        jfl$savedGround = self.isOnGround();
        jfl$savedSprint = self.isSprinting();

        self.fallDistance = Math.max(self.fallDistance, 0.1f);
        self.setOnGround(false);
        self.setSprinting(false);
        jfl$critApplied = true;
    }

    @Inject(method = "attack", at = @At("RETURN"))
    private void jfl$critReturn(CallbackInfo ci) {
        if (!jfl$critApplied) return;
        jfl$critApplied = false;

        PlayerEntity self = (PlayerEntity) (Object) this;
        self.fallDistance = (float) jfl$savedFall;
        self.setOnGround(jfl$savedGround);
        self.setSprinting(jfl$savedSprint);
    }
}
