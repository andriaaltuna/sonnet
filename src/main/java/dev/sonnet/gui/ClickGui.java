package dev.sonnet.gui;

import dev.sonnet.Theme;
import dev.sonnet.modules.Module;
import dev.sonnet.modules.Modules;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/** Simple single-panel module list. Click a row to toggle. */
public class ClickGui extends Screen {
    private static final int W = 170, ROW = 18, HEAD = 24;
    public ClickGui() { super(Component.literal("Sonnet")); }

    private int left() { return (width - W) / 2; }
    private int top() { return height / 2 - (HEAD + Modules.ALL.size() * ROW) / 2; }

    @Override public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
        g.fill(0, 0, width, height, 0x60000000);
        int x = left(), y = top(), h = HEAD + Modules.ALL.size() * ROW;
        g.fill(x - 1, y - 1, x + W + 1, y + h + 1, Theme.accent(0));
        g.fill(x, y, x + W, y + h, Theme.PANEL);
        g.fill(x, y, x + W, y + HEAD, Theme.HEADER);
        g.text(font, "Sonnet", x + 8, y + 8, Theme.accent(0.25), true);
        int ry = y + HEAD;
        for (Module m : Modules.ALL) {
            boolean hover = mx >= x && mx < x + W && my >= ry && my < ry + ROW;
            if (hover) g.fill(x, ry, x + W, ry + ROW, 0x30FFFFFF);
            if (m.isEnabled()) g.fill(x, ry, x + 2, ry + ROW, Theme.accent(ry / 200.0));
            g.text(font, m.name, x + 8, ry + 5, m.isEnabled() ? Theme.TEXT : Theme.DIM, false);
            ry += ROW;
        }
    }

    @Override public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mx = event.x(), my = event.y();
        int x = left(), ry = top() + HEAD;
        for (Module m : Modules.ALL) {
            if (mx >= x && mx < x + W && my >= ry && my < ry + ROW) { m.toggle(); return true; }
            ry += ROW;
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override public boolean isPauseScreen() { return false; }
}
