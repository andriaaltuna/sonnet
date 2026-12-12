package dev.sonnet.modules;

import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.world.phys.AABB;

/**
 * Drawing goes through vanilla "Gizmos" on 26.x (the old RenderType/PoseStack way no longer exists).
 * If the build complains, this is the file: check Gizmos / GizmoStyle names and the setAlwaysOnTop() call.
 */
public final class RenderHelper {
    public void box(double x1, double y1, double z1, double x2, double y2, double z2, int argb) {
        Gizmos.cuboid(new AABB(x1, y1, z1, x2, y2, z2), GizmoStyle.stroke(argb)).setAlwaysOnTop();
    }
}
