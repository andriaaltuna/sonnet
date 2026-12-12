package dev.sonnet.modules;

import java.util.Random;

/** Slime chunks from the world seed (exact formula). Ore/structure prediction is not implemented yet. */
public class SeedEsp extends Module {
    public static long seed = 0;
    public static int radius = 6;
    public SeedEsp() { super("SeedESP", "Draws slime chunks predicted from the seed. Set it with /sonnet seed <number>."); }

    public static boolean isSlimeChunk(long seed, int cx, int cz) {
        return new Random(seed + (long) (cx * cx * 0x4c1906) + (long) (cx * 0x5ac0db)
            + (long) (cz * cz) * 0x4307a7L + (long) (cz * 0x5f24f) ^ 0x3ad8025fL).nextInt(10) == 0;
    }

    @Override public void onRender(RenderHelper r) {
        if (mc.player == null || mc.level == null || mc.level.dimension() != net.minecraft.world.level.Level.OVERWORLD) return;
        int pcx = mc.player.chunkPosition().x(), pcz = mc.player.chunkPosition().z();
        for (int dx = -radius; dx <= radius; dx++) for (int dz = -radius; dz <= radius; dz++) {
            int cx = pcx + dx, cz = pcz + dz;
            if (isSlimeChunk(seed, cx, cz)) r.box(cx << 4, -64, cz << 4, (cx << 4) + 16, 40, (cz << 4) + 16, 0xFF50FF50);
        }
    }
}
