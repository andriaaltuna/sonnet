package dev.sonnet;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.arguments.LongArgumentType;
import dev.sonnet.gui.ClickGui;
import dev.sonnet.modules.Module;
import dev.sonnet.modules.Modules;
import dev.sonnet.modules.RenderHelper;
import dev.sonnet.modules.SeedEsp;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class SonnetClient implements ClientModInitializer {
    private static KeyMapping openGui;

    @Override public void onInitializeClient() {
        openGui = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.sonnet.gui",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (openGui.consumeClick()) mc.setScreenAndShow(new ClickGui());
            for (Module m : Modules.ALL) if (m.isEnabled()) m.onTick();
        });

        ClientChunkEvents.CHUNK_LOAD.register((level, chunk) -> Modules.BASE_FINDER.scan(chunk));

        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,
            Identifier.fromNamespaceAndPath("sonnet", "hud"), (g, tick) -> Hud.render(g));

        LevelRenderEvents.BEFORE_GIZMOS.register(ctx -> {
            RenderHelper r = new RenderHelper();
            for (Module m : Modules.ALL) if (m.isEnabled()) m.onRender(r);
        });

        ClientCommandRegistrationCallback.EVENT.register((d, access) -> d.register(
            ClientCommands.literal("sonnet").then(ClientCommands.literal("seed")
                .then(ClientCommands.argument("seed", LongArgumentType.longArg()).executes(c -> {
                    SeedEsp.seed = LongArgumentType.getLong(c, "seed");
                    c.getSource().sendFeedback(Component.literal("[Sonnet] Seed set to " + SeedEsp.seed));
                    return 1;
                })))));
    }
}
