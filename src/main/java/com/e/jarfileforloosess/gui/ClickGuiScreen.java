package com.e.jarfileforloosess.gui;

import com.e.jarfileforloosess.JarFileForLoosess;
import com.e.jarfileforloosess.module.Module;
import com.e.jarfileforloosess.util.KeyUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

/** Mavi temali modul listesi. Sag Shift ile acilir/kapanir. Sol tik: ac/kapat, sag tik: keybind. */
public class ClickGuiScreen extends Screen {
    private static final int PANEL_MAX_W = 520;
    private static final int TITLE_H = 28;
    private static final int PAD = 8;
    private static final int GAP = 3;
    private static final int CELL_H = 18;
    private static final int COLS = 4;
    private static final int FOOTER_H = 44;

    private static final int COLOR_DIM = 0x99000A1E;
    private static final int COLOR_BORDER = 0xFF3D8BFF;
    private static final int COLOR_PANEL = 0xF0081A33;
    private static final int COLOR_TITLE_TOP = 0xFF3A86FF;
    private static final int COLOR_TITLE_BOTTOM = 0xFF1346C7;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_TEXT_MUTED = 0xFF9DB8E8;

    private final long openedAt = System.currentTimeMillis();

    public ClickGuiScreen() {
        super(Text.literal(JarFileForLoosess.NAME));
    }

    private List<Module> mods() {
        return JarFileForLoosess.modules.all();
    }

    private int panelW() {
        return Math.min(PANEL_MAX_W, width - 16);
    }

    private int panelH() {
        int rows = (mods().size() + COLS - 1) / COLS;
        return TITLE_H + PAD + rows * (CELL_H + GAP) + FOOTER_H;
    }

    private int panelX() {
        return (width - panelW()) / 2;
    }

    private int panelY() {
        return (height - panelH()) / 2;
    }

    private int cellW() {
        return (panelW() - 2 * PAD - (COLS - 1) * GAP) / COLS;
    }

    private int cellX(int i) {
        return panelX() + PAD + (i % COLS) * (cellW() + GAP);
    }

    private int cellY(int i) {
        return panelY() + TITLE_H + PAD + (i / COLS) * (CELL_H + GAP);
    }

    private boolean over(int i, double mx, double my) {
        int x = cellX(i);
        int y = cellY(i);
        return mx >= x && mx < x + cellW() && my >= y && my < y + CELL_H;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, COLOR_DIM);

        int x = panelX();
        int y = panelY();
        int h = panelH();

        ctx.fill(x - 1, y - 1, x + panelW() + 1, y + h + 1, COLOR_BORDER);
        ctx.fill(x, y, x + panelW(), y + h, COLOR_PANEL);

        ctx.fillGradient(x, y, x + panelW(), y + TITLE_H, COLOR_TITLE_TOP, COLOR_TITLE_BOTTOM);
        ctx.drawCenteredTextWithShadow(textRenderer, JarFileForLoosess.NAME, x + panelW() / 2, y + 10, COLOR_TEXT);

        List<Module> mods = mods();
        Module hovered = null;
        for (int i = 0; i < mods.size(); i++) {
            Module m = mods.get(i);
            boolean on = m.isEnabled();
            boolean hover = over(i, mouseX, mouseY);
            if (hover) hovered = m;

            int cx = cellX(i);
            int cy = cellY(i);
            int cw = cellW();

            int bg;
            if (on) {
                bg = hover ? 0xFF4A8DFF : 0xFF2F72F0;
            } else {
                bg = hover ? 0xFF1F3F7A : 0xFF14284F;
            }
            ctx.fill(cx, cy, cx + cw, cy + CELL_H, bg);
            ctx.fill(cx, cy, cx + 3, cy + CELL_H, on ? 0xFFBFE0FF : 0xFF2B4A85);

            ctx.drawTextWithShadow(textRenderer, m.getName(), cx + 9, cy + 5, COLOR_TEXT);
            String state = on ? "ON" : "OFF";
            ctx.drawTextWithShadow(textRenderer, state, cx + cw - textRenderer.getWidth(state) - 6, cy + 5,
                    on ? COLOR_TEXT : 0xFF7F9CD0);
        }

        int footerY = y + h - FOOTER_H;
        ctx.fill(x + PAD, footerY, x + panelW() - PAD, footerY + 1, 0xFF2B4A85);

        String line1;
        String line2;
        if (hovered != null) {
            line1 = hovered.getDescription();
            line2 = "Right click: keybind [" + KeyUtil.name(hovered.getKey()) + "]";
        } else {
            line1 = "Left click: toggle  |  Right click: keybind";
            line2 = "Right Shift: close";
        }
        ctx.drawCenteredTextWithShadow(textRenderer, line1, x + panelW() / 2, footerY + 6, COLOR_TEXT);
        ctx.drawCenteredTextWithShadow(textRenderer, line2, x + panelW() / 2, footerY + 18, COLOR_TEXT_MUTED);
        ctx.drawCenteredTextWithShadow(textRenderer, JarFileForLoosess.AUTHOR, x + panelW() / 2, footerY + 31, COLOR_TEXT_MUTED);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        List<Module> mods = mods();
        for (int i = 0; i < mods.size(); i++) {
            if (!over(i, mouseX, mouseY)) continue;
            if (button == 0) {
                mods.get(i).toggle();
                return true;
            }
            if (button == 1) {
                client.setScreen(new KeybindScreen(mods.get(i)));
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // Tus basili tutulursa (repeat) ekran hemen kapanmasin
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT && System.currentTimeMillis() - openedAt > 250) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
