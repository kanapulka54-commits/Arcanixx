package com.arkanixx;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("arkanixx.json");
    public static Config INSTANCE = new Config();

    public boolean showName = true;
    public boolean showFps = true;
    public boolean showPing = true;
    public boolean showCoords = true;
    public boolean showKeystrokes = true;
    public boolean showArmor = true;
    public boolean showPotions = true;
    public String name = "Arkanixx";
    public int hudX = 6, hudY = 6;
    public int hudColor = 0xFF7B2FF7;
    public int hudAccent = 0xFF7B2FF7;

    public boolean haloEnabled = true;
    public int haloColor = 0x7B2FF7;
    public double haloRadius = 0.7;
    public int haloParticles = 8;
    public double haloHeight = 1.0;

    public boolean hitmarkerEnabled = true;
    public int hitmarkerColor = 0xFF33CCFF;
    public int hitmarkerCritColor = 0xFFFF3355;
    public int hitmarkerMs = 220;

    public boolean damageNumbers = true;
    public int dmgNormalColor = 0xFFFFD700;
    public int dmgCritColor = 0xFFFF3355;
    public int dmgHealColor = 0xFF33CC66;

    public boolean itemOverlays = true;

    public static void load() {
        if (!Files.exists(PATH)) { save(); return; }
        try {
            String s = Files.readString(PATH);
            Config c = GSON.fromJson(s, Config.class);
            if (c != null) INSTANCE = c;
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void save() {
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(INSTANCE));
        } catch (IOException e) { e.printStackTrace(); }
    }
}
