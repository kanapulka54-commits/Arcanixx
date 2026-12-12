package com.arkanixx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

public class DamageNumbers {
    private static class Entry {
        Vec3d pos; String text; int color; long born; long life = 900;
        Entry(Vec3d p, String t, int c) { pos = p; text = t; color = c; born = System.currentTimeMillis(); }
        boolean alive() { return System.currentTimeMillis() - born < life; }
    }
    private static final List<Entry> entries = new ArrayList<>();

    public static void add(LivingEntity target, float amount, boolean crit, boolean heal) {
        if (!Config.INSTANCE.damageNumbers) return;
        int col = heal ? Config.INSTANCE.dmgHealColor
                : crit ? Config.INSTANCE.dmgCritColor
                : Config.INSTANCE.dmgNormalColor;
        String txt = (heal ? "+" : "") + String.format("%.1f", amount) + (crit ? "!" : "");
        entries.add(new Entry(target.getPos().add(0, target.getHeight() * 0.6, 0), txt, col));
        if (entries.size() > 60) entries.remove(0);
    }

    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        entries.removeIf(e -> !e.alive());

        int w = mc.getWindow().getScaledWidth();
        int h = mc.getWindow().getScaledHeight();
        Vec3d cam = mc.gameRenderer.getCamera().getPos();

        for (Entry e : entries) {
            double dx = e.pos.x - cam.x, dy = e.pos.y - cam.y, dz = e.pos.z - cam.z;
            double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (dist > 24) continue;
            float k = (float) (1.0 - Math.min(dist / 24.0, 1.0));
            int x = w / 2 + (int) (dx / dist * 80 * k);
            int y = h / 2 - (int) (dy / dist * 60 * k) - 20;
            long age = System.currentTimeMillis() - e.born;
            int alpha = (int) (255 * (1.0f - (float) age / e.life));
            int col = (alpha « 24) | (e.color & 0xFFFFFF);
            ctx.drawTextWithShadow(mc.textRenderer, e.text, x, y, col);
        }
    }
}
