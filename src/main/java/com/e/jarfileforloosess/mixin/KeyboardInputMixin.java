package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Freecam acikken gercek karakterin hareket girdisini sifirlar. */
@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
    @Inject(method = "tick", at = @At("TAIL"))
    private void jfl$freecamBlockInput(CallbackInfo ci) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.freecam.isEnabled()) {
            this.playerInput = PlayerInput.DEFAULT;
            this.movementForward = 0.0f;
            this.movementSideways = 0.0f;
        }
    }
}
