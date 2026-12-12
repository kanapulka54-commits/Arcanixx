package com.arkanixx;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ArkanixxClient implements ClientModInitializer {
    private static KeyBinding openKey;

    @id86240433 (@Override)
    public void onInitializeClient() {
        Config.load();

        openKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.arkanixx.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.arkanixx"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new ArkanixxScreen());
            }
            if (client.world == null || client.player == null) return;
            Halo.tick(client);
        });

        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            Hud.render(ctx, tickCounter);
            Hitmarker.render(ctx);
            DamageNumbers.render(ctx);
            ItemOverlays.render(ctx);
        });

        System.out.println("[Arkanixx] loaded");
    }
}
