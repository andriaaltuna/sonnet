package dev.sonnet.modules;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

/** Boxes around living entities through walls: players cyan, hostile red, others yellow. */
public class EntityEsp extends Module {
    public EntityEsp() { super("EntityESP", "Boxes around players and mobs."); }

    @Override public void onRender(RenderHelper r) {
        for (Entity e : Ents.all()) {
            if (e == mc.player || !(e instanceof LivingEntity)) continue;
            int color = e instanceof Player ? 0xFF50E6FF : e instanceof Enemy ? 0xFFFF4040 : 0xFFFFFF50;
            AABB b = e.getBoundingBox();
            r.box(b.minX, b.minY, b.minZ, b.maxX, b.maxY, b.maxZ, color);
        }
    }
}
