package dev.sonnet.modules;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Scores chunks by player-made blocks and boxes the ones over the threshold. */
public class BaseFinder extends Module {
    public static int threshold = 12;
    private final Map<ChunkPos, Integer> flagged = new ConcurrentHashMap<>();
    public BaseFinder() { super("BaseFinder", "Highlights chunks with lots of player-placed blocks."); }
    @Override public void onDisable() { flagged.clear(); }

    private static int weight(Block b) {
        if (b instanceof ChestBlock || b instanceof BarrelBlock || b instanceof ShulkerBoxBlock || b instanceof EnderChestBlock) return 5;
        if (b instanceof BedBlock || b instanceof FurnaceBlock || b instanceof CraftingTableBlock
            || b instanceof AbstractBannerBlock || b instanceof SignBlock || b instanceof HopperBlock || b instanceof TorchBlock) return 2;
        if (b instanceof StairBlock || b instanceof SlabBlock || b instanceof GlassBlock || b instanceof DoorBlock || b instanceof FenceBlock) return 1;
        return 0;
    }

    /** Called from the chunk-load event. */
    public void scan(LevelChunk chunk) {
        if (!isEnabled()) return;
        int score = 0;
        for (LevelChunkSection sec : chunk.getSections()) {
            if (sec == null || sec.hasOnlyAir()) continue;
            for (int x = 0; x < 16; x++) for (int y = 0; y < 16; y++) for (int z = 0; z < 16; z++)
                score += weight(sec.getBlockState(x, y, z).getBlock());
        }
        ChunkPos cp = chunk.getPos();
        if (score >= threshold) {
            if (flagged.put(cp, score) == null && mc.player != null)
                mc.player.displayClientMessage(net.minecraft.network.chat.Component.literal(
                    "[Sonnet] Possible base at " + cp.getMinBlockX() + ", " + cp.getMinBlockZ() + " (score " + score + ")"), false);
        } else flagged.remove(cp);
    }

    @Override public void onRender(RenderHelper r) {
        for (ChunkPos cp : flagged.keySet())
            r.box(cp.getMinBlockX(), -64, cp.getMinBlockZ(), cp.getMaxBlockX() + 1, 320, cp.getMaxBlockZ() + 1, 0xFFFF5050);
    }
}
