package dev.sonnet.modules;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

/** Attacks the nearest hostile mob in range when your weapon is charged. Set players=true to include players. */
public class KillAura extends Module {
    public static double range = 4.0;
    public static boolean players = false;
    public KillAura() { super("KillAura", "Auto-attacks nearby hostile mobs."); }

    @Override public void onTick() {
        if (mc.player == null || mc.gameMode == null) return;
        if (mc.player.getAttackStrengthScale(0.0f) < 1.0f) return;
        Entity best = null; double bestD = range;
        for (Entity e : Ents.all()) {
            if (e == mc.player || !(e instanceof LivingEntity le) || !le.isAlive()) continue;
            if (!(e instanceof Enemy) && !(players && e instanceof Player)) continue;
            double d = mc.player.distanceTo(e);
            if (d < bestD) { bestD = d; best = e; }
        }
        if (best != null) {
            mc.gameMode.attack(mc.player, best);
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }
}
