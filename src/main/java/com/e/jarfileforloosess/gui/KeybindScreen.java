package com.e.jarfileforloosess.gui;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.Module;
import com.e.jarfileforloosess.util.KeyUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** Bir modul icin tus atama ekrani: tus ekle/degistir, tusu sil. */
public class KeybindScreen extends Screen {
    private static final int PANEL_W = 260;
    private static final int PANEL_H = 160;
    private static final int TITLE_H = 28;
    private static final int PAD = 8;
    private static final int BTN_H = 20;
    private static final int BTN_GAP = 6;

    private static final int COLOR_DIM = 0x99000A1E;
    private static final int COLOR_BORDER = 0xFF3D8BFF;
    private static final int COLOR_PANEL = 0xF0081A33;
    private static final int COLOR_TITLE_TOP = 0xFF3A86FF;
    private static final int COLOR_TITLE_BOTTOM = 0xFF1346C7;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_TEXT_MUTED = 0xFF9DB8E8;

    private final Module module;
    private boolean listening;
    private String message = "";

    public KeybindScreen(Module module) {
        super(Text.literal(module.getName() + " keybind"));
        this.module = module;
    }

    private int px() {
        return (width - PANEL_W) / 2;
    }

    private int py() {
        return (height - PANEL_H) / 2;
    }

    private int btnX() {
        return px() + PAD;
    }

    private int btnW() {
        return PANEL_W - 2 * PAD;
    }

    private int btnY(int i) {
        return py() + TITLE_H + 40 + i * (BTN_H + BTN_GAP);
    }

    private boolean overBtn(int i, double mx, double my) {
        return mx >= btnX() && mx < btnX() + btnW() && my >= btnY(i) && my < btnY(i) + BTN_H;
    }

    private void drawButton(DrawContext ctx, int i, String label, boolean enabled, int mouseX, int mouseY) {
        boolean hover = enabled && overBtn(i, mouseX, mouseY);
        int bg = !enabled ? 0xFF0E1D38 : (hover ? 0xFF4A8DFF : 0xFF2F72F0);
        ctx.fill(btnX(), btnY(i), btnX() + btnW(), btnY(i) + BTN_H, bg);
        ctx.drawCenteredTextWithShadow(textRenderer, label, btnX() + btnW() / 2, btnY(i) + 6,
                enabled ? COLOR_TEXT : 0xFF5A6F99);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, COLOR_DIM);

        int x = px();
        int y = py();
        ctx.fill(x - 1, y - 1, x + PANEL_W + 1, y + PANEL_H + 1, COLOR_BORDER);
        ctx.fill(x, y, x + PANEL_W, y + PANEL_H, COLOR_PANEL);

        ctx.fillGradient(x, y, x + PANEL_W, y + TITLE_H, COLOR_TITLE_TOP, COLOR_TITLE_BOTTOM);
        ctx.drawCenteredTextWithShadow(textRenderer, module.getName() + " - Keybind", x + PANEL_W / 2, y + 10, COLOR_TEXT);

        String status = listening
                ? "Press a key...  (Esc = cancel)"
                : "Current key: " + KeyUtil.name(module.getKey());
        ctx.drawCenteredTextWithShadow(textRenderer, status, x + PANEL_W / 2, y + TITLE_H + 10, COLOR_TEXT);
        if (!message.isEmpty()) {
            ctx.drawCenteredTextWithShadow(textRenderer, message, x + PANEL_W / 2, y + TITLE_H + 23, COLOR_TEXT_MUTED);
        }

        drawButton(ctx, 0, module.hasKey() ? "Change Key" : "Add Key", true, mouseX, mouseY);
        drawButton(ctx, 1, "Remove Key", module.hasKey(), mouseX, mouseY);
        drawButton(ctx, 2, "Back", true, mouseX, mouseY);

        ctx.drawCenteredTextWithShadow(textRenderer, JarFileForLoosess.AUTHOR, x + PANEL_W / 2, y + PANEL_H - 12, COLOR_TEXT_MUTED);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        if (overBtn(0, mouseX, mouseY)) {
            listening = true;
            message = "";
            return true;
        }
        if (overBtn(1, mouseX, mouseY) && module.hasKey()) {
            module.setKey(-1);
            JarFileForLoosess.modules.saveKeys();
            listening = false;
            message = "Key removed";
            return true;
        }
        if (overBtn(2, mouseX, mouseY)) {
            back();
            return true;
        }
        listening = false;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (listening) {
            if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
                listening = false;
                return true;
            }
            if (keyCode == GLFW.GLFW_KEY_UNKNOWN) {
                return true;
            }
            if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
                message = "Right Shift opens the GUI, pick another key";
                return true;
            }
            module.setKey(keyCode);
            JarFileForLoosess.modules.saveKeys();
            listening = false;
            message = "Key set";
            return true;
        }

        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            back();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    private void back() {
        client.setScreen(new ClickGuiScreen());
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
