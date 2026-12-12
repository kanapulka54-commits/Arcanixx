package com.arkanixx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Hitmarker {
    private static long hitTime = 0;
    private static boolean wasCrit = false;

    public static void onHit(boolean crit) {
        hitTime = System.currentTimeMillis();
        wasCrit = crit;
    }

    public static void render(DrawContext ctx) {
        Config c = Config.INSTANCE;
        if (!c.hitmarkerEnabled || hitTime == 0) return;
        long elapsed = System.currentTimeMillis() - hitTime;
        if (elapsed > c.hitmarkerMs) { hitTime = 0; return; }

        float progress = (float) elapsed / c.hitmarkerMs;
        MinecraftClient mc = MinecraftClient.getInstance();
        int w = mc.getWindow().getScaledWidth();
        int h = mc.getWindow().getScaledHeight();
        int cx = w / 2, cy = h / 2;
        int color = wasCrit ? c.hitmarkerCritColor : c.hitmarkerColor;
        int alpha = (int) ((1.0f - progress) * 255);
        int col = (alpha « 24) | (color & 0xFFFFFF);

        int arm = 6;
        ctx.fill(cx - arm, cy - arm, cx - 2, cy - 2, col);
        ctx.fill(cx + 2, cy - arm, cx + arm, cy - 2, col);
        ctx.fill(cx - arm, cy + 2, cx - 2, cy + arm, col);
        ctx.fill(cx + 2, cy + 2, cx + arm, cy + arm, col);
    }
}
