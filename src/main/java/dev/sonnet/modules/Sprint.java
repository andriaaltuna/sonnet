package dev.sonnet.modules;

public class Sprint extends Module {
    public Sprint() { super("Sprint", "Always sprint while moving forward."); }
    @Override public void onTick() {
        if (mc.player != null && mc.options.keyUp.isDown()) mc.player.setSprinting(true);
    }
}
