package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.JarFileForLoosess;
import net.minecraft.client.MinecraftClient;

public abstract class Module {
    protected static final MinecraftClient mc = MinecraftClient.getInstance();

    private final String name;
    private final String description;
    private boolean enabled;
    private int key = -1; // -1 = tus atanmamis

    protected Module(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public int getKey() {
        return key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public boolean hasKey() {
        return key != -1;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) {
            onEnable();
        } else {
            onDisable();
        }
    }

    protected void onEnable() {}

    protected void onDisable() {}

    /** Sadece modul aciksa ve oyuncu/dunya varsa her tick cagrilir. */
    public void onTick() {}

    /** Freecam aciksa gercek karakter hareket etmemeli. */
    protected static boolean freecamOn() {
        ModuleManager mm = JarFileForLoosess.modules;
        return mm != null && mm.freecam.isEnabled();
    }
}
