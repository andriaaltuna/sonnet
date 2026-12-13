package dev.sonnet.modules;

/** Hover flight: Space goes up, Shift goes down, plus a small forward speed boost. */
public class Flight extends Module {
    public static double speed = 0.5;
    public Flight() { super("Flight", "Fly with Space/Shift. Best used in singleplayer."); }

    @Override public void onTick() {
        if (mc.player == null) return;
        double y = 0;
        if (mc.options.keyJump.isDown()) y = speed;
        if (mc.options.keyShift.isDown()) y = -speed;
        mc.player.setDeltaMovement(mc.player.getDeltaMovement().multiply(1.05, 0.0, 1.05).add(0.0, y, 0.0));
    }
}
