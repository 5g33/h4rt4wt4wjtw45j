package com.e.jarfileforloosess;

import com.e.jarfileforloosess.gui.ClickGuiScreen;
import com.e.jarfileforloosess.gui.Hud;
import com.e.jarfileforloosess.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JarFileForLoosess implements ClientModInitializer {
    public static final String NAME = "JarFileForLOOSESS";
    public static final String AUTHOR = "made by 5g33";
    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    /** Mixin'ler null kontrolu yaparak buraya erisir. */
    public static ModuleManager modules;

    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        modules.loadKeys();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.jarfileforloosess.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.jarfileforloosess"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null && client.player != null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }
            if (client.player != null && client.world != null) {
                modules.tick();
            }
        });

        HudRenderCallback.EVENT.register(Hud::render);

        WorldRenderEvents.AFTER_TRANSLUCENT.register(ctx -> {
            ModuleManager mm = modules;
            if (mm == null || !mm.chestEsp.isEnabled()) return;
            try {
                mm.chestEsp.render(ctx);
            } catch (Throwable t) {
                LOGGER.error("ChestEsp cizim hatasi, kapatildi", t);
                mm.chestEsp.setEnabled(false);
            }
        });

        LOGGER.info("{} yuklendi - {}", NAME, AUTHOR);
    }
}
