package com.arkanixx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class ArkanixxScreen extends Screen {
    private static final int BG_TOP = 0xF00E0820;
    private static final int BG_BOTTOM = 0xF02A0E4E;
    private static final int ACCENT = 0xFF7B2FF7;
    private static final int ACCENT_DIM = 0xFF4A2A7A;
    private static final int TEXT_ON = 0xFFFFFFFF;
    private static final int TEXT_OFF = 0xFFB0A0C0;

    public ArkanixxScreen() { super(Text.literal("Arkanixx")); }

    @id86240433 (@Override)
    protected void init() {
        int left = this.width / 2 - 160;
        int right = this.width / 2 + 10;
        int w = 150, h = 18, step = 22;
        int y = 62;

        addToggle(left, y, w, h, "HUD", () -> Config.INSTANCE.showName,
                v -> { Config.INSTANCE.showName = v; Config.save(); }); y += step;
        addToggle(left, y, w, h, "Keystrokes", () -> Config.INSTANCE.showKeystrokes,
                v -> { Config.INSTANCE.showKeystrokes = v; Config.save(); }); y += step;
        addToggle(left, y, w, h, "Armor", () -> Config.INSTANCE.showArmor,
                v -> { Config.INSTANCE.showArmor = v; Config.save(); }); y += step;
        addToggle(left, y, w, h, "Potions", () -> Config.INSTANCE.showPotions,
                v -> { Config.INSTANCE.showPotions = v; Config.save(); }); y += step;
        addToggle(left, y, w, h, "Coordinates", () -> Config.INSTANCE.showCoords,
                v -> { Config.INSTANCE.showCoords = v; Config.save(); }); y += step;
        addToggle(left, y, w, h, "FPS / Ping", () -> Config.INSTANCE.showFps,
                v -> { Config.INSTANCE.showFps = v; Config.INSTANCE.showPing = v; Config.save(); });

        int y2 = 62;
        addToggle(right, y2, w, h, "Halo", () -> Config.INSTANCE.haloEnabled,
                v -> { Config.INSTANCE.haloEnabled = v; Config.save(); }); y2 += step;
        addToggle(right, y2, w, h, "Hitmarker", () -> Config.INSTANCE.hitmarkerEnabled,
                v -> { Config.INSTANCE.hitmarkerEnabled = v; Config.save(); }); y2 += step;
        addToggle(right, y2, w, h, "Damage Numbers", () -> Config.INSTANCE.damageNumbers,
                v -> { Config.INSTANCE.damageNumbers = v; Config.save(); }); y2 += step;
        addToggle(right, y2, w, h, "Item Overlays", () -> Config.INSTANCE.itemOverlays,
                v -> { Config.INSTANCE.itemOverlays = v; Config.save(); });

        addDrawableChild(new PurpleButton(this.width / 2 - 40, this.height - 42, 80, 20,
                "Закрыть", this::close));
    }

    private void addToggle(int x, int y, int w, int h, String label,
                           BooleanSupplier getter, Consumer<Boolean> setter) {
        addDrawableChild(new PurpleToggle(x, y, w, h, label, getter, setter));
    }

    @id86240433 (@Override)
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fillGradient(0, 0, this.width, this.height, BG_TOP, BG_BOTTOM);
        ctx.fill(0, 0, this.width, 2, ACCENT);
        ctx.fill(0, this.height - 2, this.width, this.height, ACCENT);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "ARKANIXX", this.width / 2, 22, ACCENT);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "visual build", this.width / 2, 40, TEXT_OFF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @id86240433 (@Override)
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) { this.close(); return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @id86240433 (@Override)
    public boolean shouldPause() { return false; }

    static class PurpleToggle extends ClickableWidget {
        private final String label;
        p
