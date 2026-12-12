package dev.sonnet.modules;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ShapeRenderer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * THE MOST LIKELY FILE TO NEED FIXING for 26.2: rendering APIs change often.
 * All drawing goes through box() so only this class needs touching.
 * Draws wireframe boxes through walls using the vanilla "lines" render type.
 */
public final class RenderHelper {
    private final PoseStack pose; private final MultiBufferSource buffers; private final Vec3 cam;
    public RenderHelper(PoseStack pose, MultiBufferSource buffers, Vec3 cam) { this.pose = pose; this.buffers = buffers; this.cam = cam; }

    public void box(double x1, double y1, double z1, double x2, double y2, double z2, int argb) {
        VertexConsumer vc = buffers.getBuffer(RenderType.lines());
        float a = (argb >>> 24 & 255) / 255f, r = (argb >> 16 & 255) / 255f, g = (argb >> 8 & 255) / 255f, b = (argb & 255) / 255f;
        AABB bb = new AABB(x1, y1, z1, x2, y2, z2).move(-cam.x, -cam.y, -cam.z);
        ShapeRenderer.renderLineBox(pose, vc, bb, r, g, b, a);
    }
}
