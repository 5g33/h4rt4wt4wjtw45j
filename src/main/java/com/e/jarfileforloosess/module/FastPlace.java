package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.mixin.MinecraftClientAccessor;

public class FastPlace extends Module {
    public FastPlace() {
        super("FastPlace", "Removes the delay between placing blocks / using items");
    }

    @Override
    public void onTick() {
        ((MinecraftClientAccessor) mc).jfl$setItemUseCooldown(0);
    }
}
