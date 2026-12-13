package dev.sonnet.modules;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Xray-style ore ESP. It reads blocks of chunks your game has already loaded, so it works in
 * singleplayer and shows real ores. It is NOT seed prediction. Servers with anti-xray send fake data.
 */
public class OreEsp extends Module {
    private record Hit(int x, int y, int z, int color) {}
    private final List<Hit> hits = new ArrayList<>();
    private final Set<Long> scanned = new HashSet<>();
    private Object lastLevel;
    public static int radius = 4;

    public OreEsp() { super("Xray", "Highlights diamond, emerald, gold and ancient debris in loaded chunks."); }
    @Override public void onDisable() { hits.clear(); scanned.clear(); }

    private static int color(Block b) {
        if (b == Blocks.DIAMOND_ORE || b == Blocks.DEEPSLATE_DIAMOND_ORE) return 0xFF50E6FF;
        if (b == Blocks.EMERALD_ORE || b == Blocks.DEEPSLATE_EMERALD_ORE) return 0xFF50FF50;
        if (b == Blocks.GOLD_ORE || b == Blocks.DEEPSLATE_GOLD_ORE || b == Blocks.NETHER_GOLD_ORE) return 0xFFFFE040;
        if (b == Blocks.ANCIENT_DEBRIS) return 0xFFFF8030;
        return 0;
    }

    @Override public void onTick() {
        if (mc.player == null || mc.level == null) return;
        if (lastLevel != mc.level) { hits.clear(); scanned.clear(); lastLevel = mc.level; }
        int pcx = mc.player.chunkPosition().x(), pcz = mc.player.chunkPosition().z();
        int budget = 2;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int dx = -radius; dx <= radius && budget > 0; dx++) for (int dz = -radius; dz <= radius && budget > 0; dz++) {
            int cx = pcx + dx, cz = pcz + dz;
            long key = ChunkPos.asLong(cx, cz);
            if (scanned.contains(key) || !mc.level.getChunkSource().hasChunk(cx, cz)) continue;
            LevelChunk chunk = mc.level.getChunk(cx, cz);
            for (int x = 0; x < 16; x++) for (int z = 0; z < 16; z++) for (int y = -64; y < 128; y++) {
                pos.set((cx << 4) + x, y, (cz << 4) + z);
                int c = color(chunk.getBlockState(pos).getBlock());
                if (c != 0) hits.add(new Hit(pos.getX(), y, pos.getZ(), c));
            }
            scanned.add(key);
            budget--;
        }
    }

    @Override public void onRender(RenderHelper r) {
        for (Hit h : hits) r.box(h.x, h.y, h.z, h.x + 1, h.y + 1, h.z + 1, h.color);
    }
}
