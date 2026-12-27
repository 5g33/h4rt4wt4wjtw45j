package com.e.jarfileforloosess.mixin;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.ModuleManager;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** X-Ray: acikken sadece listedeki bloklarin yuzeyleri cizilir. */
@Mixin(Block.class)
public abstract class BlockMixin {
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private static void jfl$shouldDrawSide(BlockState state, BlockState otherState, Direction side,
                                           CallbackInfoReturnable<Boolean> cir) {
        ModuleManager mm = JarFileForLoosess.modules;
        if (mm != null && mm.xray.isEnabled()) {
            cir.setReturnValue(mm.xray.isVisible(state.getBlock()));
        }
    }
}
