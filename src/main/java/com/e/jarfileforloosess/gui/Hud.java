package com.e.jarfileforloosess.gui;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.util.Comparator;
import java.util.List;

public final class Hud {
    private Hud() {}

    public static void render(DrawContext ctx, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden || mc.player == null || JarFileForLoosess.modules == null) return;

        TextRenderer tr = mc.textRenderer;

        // sol ust: filigran
        ctx.drawTextWithShadow(tr, JarFileForLoosess.NAME, 4, 4, 0xFF4D9BFF);
        ctx.drawTextWithShadow(tr, JarFileForLoosess.AUTHOR, 4, 15, 0xFF9DB8E8);

        // sag ust: acik moduller
        List<Module> active = JarFileForLoosess.modules.all().stream()
                .filter(Module::isEnabled)
                .sorted(Comparator.comparingInt((Module m) -> tr.getWidth(m.getName())).reversed())
                .toList();

        int screenW = ctx.getScaledWindowWidth();
        int y = 4;
        for (Module m : active) {
            String name = m.getName();
            int x = screenW - tr.getWidth(name) - 4;
            ctx.fill(x - 3, y - 1, screenW, y + 9, 0x80081A33);
            ctx.fill(screenW - 2, y - 1, screenW, y + 9, 0xFF3A86FF);
            ctx.drawTextWithShadow(tr, name, x, y, 0xFF8FC1FF);
            y += 11;
        }
    }
}
