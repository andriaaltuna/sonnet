package dev.sonnet.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import java.util.List;

/** One place to get the loaded entities. If the build complains about entitiesForRendering, fix it here only. */
public final class Ents {
    public static Iterable<Entity> all() {
        var level = Minecraft.getInstance().level;
        if (level == null) return List.of();
        return level.entitiesForRendering();
    }
}
