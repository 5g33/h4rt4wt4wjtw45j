package com.e.jarfileforloosess.util;

import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class KeyUtil {
    private KeyUtil() {}

    public static String name(int keyCode) {
        if (keyCode == GLFW.GLFW_KEY_UNKNOWN) return "None";
        return InputUtil.Type.KEYSYM.createFromCode(keyCode).getLocalizedText().getString();
    }
}
