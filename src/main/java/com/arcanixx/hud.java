package com.arkanixx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;

public class Hud {
    private static int frames = 0, fps = 0;
    private static long lastSecond = System.currentTimeMillis();

    public static void render(DrawContext ctx, RenderTickCounter tick) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden || mc.player == null) return;

        frames++;
        long now = System.currentTimeMillis();
        if (now - lastSecond >= 1000) { fps = frames; frames = 0; lastSecond = now; }

        Config c = Config.INSTANCE;
        int x = c.hudX, y = c.hudY, line = 10;

        if (c.showName)  { ctx.drawTextWithShadow(mc.textRenderer, c.name, x, y, c.hudColor); y += line; }
        if (c.showFps)   { ctx.drawTextWithShadow(mc.textRenderer, fps + " fps", x, y, c.hudColor); y += line; }
        if (c.showPing) {
            int ping = 0;
            if (mc.getNetworkHandler() != null) {
                PlayerListEntry e = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (e != null) ping = e.getLatency();
            }
            ctx.drawTextWithShadow(mc.textRenderer, ping + " ms", x, y, c.hudColor); y += line;
        }
        if (c.showCoords) {
            String s = String.format("XYZ %.1f %.1f %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            ctx.drawTextWithShadow(mc.textRenderer, s, x, y, c.hudColor); y += line;
        }

        if (c.showArmor)      renderArmor(mc, ctx);
        if (c.showKeystrokes) renderKeystrokes(mc, ctx);
        if (c.showPotions)    renderPotions(mc, ctx, c.hudColor);
    }

    private static void renderKeystrokes(MinecraftClient mc, DrawContext ctx) {
        int size = 12, gap = 2;
        int w = mc.getWindow().getScaledWidth();
        int h = mc.getWindow().getScaledHeight();
        int bx = w - (size * 3 + gap * 2 + 6);
        int by = h - (size * 2 + gap + 6);
        int off = 0x66000000;
        int on  = Config.INSTANCE.hudAccent;

        key(mc, ctx, bx + size + gap, by, size, "W", mc.options.forwardKey.isPressed(), on, off);
        key(mc, ctx, bx, by + size + gap, size, "A", mc.options.leftKey.isPressed(), on, off);
        key(mc, ctx, bx + size + gap, by + size + gap, size, "S", mc.options.backKey.isPressed(), on, off);
        key(mc, ctx, bx + (size + gap) * 2, by + size + gap, size, "D", mc.options.rightKey.isPressed(), on, off);
        int spY = by + (size + gap) * 2;
        int spW = size * 3 + gap * 2;
        ctx.fill(bx, spY, bx + spW, spY + 4, mc.options.jumpKey.isPressed() ? on : off);
    }

    private static void key(MinecraftClient mc, DrawContext ctx, int x, int y, int size,
                            String label, boolean pressed, int on, int off) {
        ctx.fill(x, y, x + size, y + size, pressed ? on : off);
        int tx = x + (size - mc.textRenderer.getWidth(label)) / 2;
        int ty = y + (size - 8) / 2;
        ctx.drawTextWithShadow(mc.textRenderer, label, tx, ty, 0xFFFFFFFF);
    }

    private static void renderArmor(MinecraftClient mc, DrawContext ctx) {
        int h = mc.getWindow().getScaledHeight();
        int slot = 18, pad = 2, x = 6;
        int y = h - (slot * 4 + pad * 3) - 6;
        EquipmentSlot[] order = { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };
        for (EquipmentSlot eq : order) {
            ItemStack st = mc.player.getEquippedStack(eq);
            ctx.fill(x, y, x + slot, y + slot, 0x66000000);
            if (!st.isEmpty()) {
                ctx.drawItem(st, x + 1, y + 1);
                if (st.isDamageable()) {
                    int max = st.getMaxDamage();
