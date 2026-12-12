package com.arkanixx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.DustParticleEffect;
import org.joml.Vector3f;

public class Halo {
    public static void tick(MinecraftClient mc) {
        Config c = Config.INSTANCE;
        if (!c.haloEnabled || mc.player == null || mc.world == null) return;

        int rgb = c.haloColor;
        float r = ((rgb » 16) & 0xFF) / 255f;
        float g = ((rgb » 8) & 0xFF) / 255f;
        float b = (rgb & 0xFF) / 255f;
        DustParticleEffect dust = new DustParticleEffect(new Vector3f(r, g, b), 1.0f);

        double cx = mc.player.getX();
        double cy = mc.player.getY() + c.haloHeight;
        double cz = mc.player.getZ();
        int n = Math.max(4, c.haloParticles);
        for (int i = 0; i < n; i++) {
            double a = (Math.PI * 2.0 / n) * i + (mc.player.age * 0.02);
            double px = cx + Math.cos(a) * c.haloRadius;
            double pz = cz + Math.sin(a) * c.haloRadius;
            mc.world.addParticle(dust, px, cy, pz, 0.0, 0.0, 0.0);
        }
    }
}
