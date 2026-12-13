package dev.sonnet.modules;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import java.util.UUID;

/**
 * SINGLEPLAYER ONLY. Toggle it on while holding an item: you get another copy of the stack, then it turns itself off.
 * It talks to the built-in singleplayer server, so on a real server it does nothing.
 */
public class Dupe extends Module {
    public Dupe() { super("Dupe", "Singleplayer: copies the item in your hand."); }

    @Override public void onEnable() {
        var server = mc.getSingleplayerServer();
        if (server != null && mc.player != null) {
            ItemStack held = mc.player.getMainHandItem().copy();
            UUID id = mc.player.getUUID();
            if (!held.isEmpty()) server.execute(() -> {
                ServerPlayer sp = server.getPlayerList().getPlayer(id);
                if (sp != null) sp.getInventory().add(held);
            });
        }
        setEnabled(false);
    }
}
