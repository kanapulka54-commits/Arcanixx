int left = max - st.getDamage();
                    float pct = (float) left / max;
                    int col = pct > 0.5f ? 0xFF33CC33 : pct > 0.2f ? 0xFFFFAA00 : 0xFFDD3333;
                    ctx.fill(x + 1, y + slot - 3, x + slot - 1, y + slot - 1, col);
                }
            }
            y += slot + pad;
        }
    }

    private static void renderPotions(MinecraftClient mc, DrawContext ctx, int color) {
        int w = mc.getWindow().getScaledWidth();
        int x = w - 140, y = 6;
        for (StatusEffectInstance eff : mc.player.getStatusEffects()) {
            String name = eff.getEffectType().value().getName().getString();
            int sec = eff.getDuration() / 20;
            String s = String.format("%s %d:%02d%s", name, sec / 60, sec % 60,
                    eff.getAmplifier() > 0 ? (" " + (eff.getAmplifier() + 1)) : "");
            ctx.drawTextWithShadow(mc.textRenderer, s, x, y, color);
            y += 10;
        }
    }
}
