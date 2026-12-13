package dev.sonnet;

import dev.sonnet.modules.Module;
import dev.sonnet.modules.Modules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class Hud {
    public static void render(GuiGraphicsExtractor g) {
        Minecraft mc = Minecraft.getInstance();
        var font = mc.font;
        g.text(font, "Sonnet", 6, 6, Theme.accent(0), true);
        if (Modules.INFO.isEnabled() && mc.player != null)
            g.text(font, String.format("XYZ %.0f %.0f %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ()), 6, 18, Theme.TEXT, true);
        int y = 6;
        for (Module m : Modules.ALL) {
            if (!m.isEnabled()) continue;
            int w = font.width(m.name), x = g.guiWidth() - w - 8;
            g.fill(x - 3, y - 1, g.guiWidth(), y + 10, 0x90101018);
            g.fill(g.guiWidth() - 2, y - 1, g.guiWidth(), y + 10, Theme.accent(y / 100.0));
            g.text(font, m.name, x, y, Theme.accent(y / 100.0), false);
            y += 11;
        }
    }
}
