package dev.sonnet.modules;

import net.minecraft.client.Minecraft;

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
        if (mc.player != null) mc.player.displayClientMessage(
            net.minecraft.network.chat.Component.literal("[Sonnet] " + name + (on ? " on" : " off")), true);
    }
    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
    /** Called from the world render event with the camera-relative setup done by RenderHelper. */
    public void onRender(RenderHelper r) {}
}
