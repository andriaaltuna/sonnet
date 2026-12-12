package dev.sonnet;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.arguments.LongArgumentType;
import dev.sonnet.gui.ClickGui;
import dev.sonnet.modules.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class SonnetClient implements ClientModInitializer {
    private static KeyMapping openGui;

    @Override public void onInitializeClient() {
        // NOTE: the KeyMapping constructor/category argument changed in recent versions. Fix here if it errors.
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.sonnet.gui",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openGui.consumeClick()) mc.setScreen(new ClickGui());
            for (Module m : Modules.ALL) if (m.isEnabled()) m.onTick();
        });

        ClientChunkEvents.CHUNK_LOAD.register((level, chunk) -> Modules.BASE_FINDER.scan(chunk));

        HudRenderCallback.EVENT.register((g, tick) -> Hud.render(g));

        WorldRenderEvents.END_MAIN.register(ctx -> {
            RenderHelper r = new RenderHelper(ctx.matrices(), ctx.consumers(), ctx.camera().position());
            for (Module m : Modules.ALL) if (m.isEnabled()) m.onRender(r);
        });

        ClientCommandRegistrationCallback.EVENT.register((d, access) -> d.register(
            ClientCommandManager.literal("sonnet").then(ClientCommandManager.literal("seed")
                .then(ClientCommandManager.argument("seed", LongArgumentType.longArg()).executes(c -> {
                    SeedEsp.seed = LongArgumentType.getLong(c, "seed");
                    c.getSource().sendFeedback(Component.literal("[Sonnet] Seed set to " + SeedEsp.seed));
                    return 1;
                })))));
    }
}
