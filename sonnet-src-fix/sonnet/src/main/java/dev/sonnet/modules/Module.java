package dev.sonnet.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public abstract class Module {
    protected static final Minecraft mc = Minecraft.getInstance();
    public final String name, description;
    private boolean enabled;
    protected Module(String name, String description) { this.name = name; this.description = description; }
    public boolean isEnabled() { return enabled; }
    public void toggle() { setEnabled(!enabled); }
    public void setEnabled(boolean on) {
        if (on == enabled) return;
        enabled = on;
        if (on) onEnable(); else onDisable();
        if (mc.gui != null) mc.gui.setOverlayMessage(Component.literal("[Sonnet] " + name + (on ? " on" : " off")), false);
    }
    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
    public void onRender(RenderHelper r) {}
}
