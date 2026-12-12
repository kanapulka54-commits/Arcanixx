y, w, h, Text.literal(label)); this.label = label; this.getter = getter; this.setter = setter;
        }
        @id86240433 (@Override)
        protected void renderWidget(DrawContext ctx, int mouseX, int mouseY, float delta) {
            boolean on = getter.getAsBoolean(); boolean hov = this.isHovered();
            ctx.fill(getX(), getY(), getX() + width, getY() + height, hov ? 0xCC2A1A4E : 0xCC1A0E2E);
            int border = on ? ACCENT : ACCENT_DIM;
            ctx.fill(getX(), getY(), getX() + width, getY() + 1, border);
            ctx.fill(getX(), getY() + height - 1, getX() + width, getY() + height, border);
            ctx.fill(getX(), getY(), getX() + 1, getY() + height, border);
            ctx.fill(getX() + width - 1, getY(), getX() + width, getY() + height, border);
            int indX = getX() + width - 10, indY = getY() + height / 2;
            ctx.fill(indX - 4, indY - 4, indX + 4, indY + 4, on ? ACCENT : 0xFF3A2A5A);
            ctx.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, label, getX() + 6, getY() + (height - 8) / 2, on ? TEXT_ON : TEXT_OFF);
        }
        @id86240433 (@Override) public void onClick(double mx, double my) { setter.accept(!getter.getAsBoolean()); }
    }

    static class PurpleButton extends ClickableWidget {
        private final String label; private final Runnable action;
        PurpleButton(int x, int y, int w, int h, String label, Runnable action) {
            super(x, y, w, h, Text.literal(label)); this.label = label; this.action = action;
        }
        @id86240433 (@Override)
        protected void renderWidget(DrawContext ctx, int mouseX, int mouseY, float delta) {
            boolean hov = this.isHovered();
            ctx.fill(getX(), getY(), getX() + width, getY() + height, hov ? 0xCC3A2A5E : 0xCC1A0E2E);
            int b = hov ? ACCENT : ACCENT_DIM;
            ctx.fill(getX(), getY(), getX() + width, getY() + 1, b);
            ctx.fill(getX(), getY() + height - 1, getX() + width, getY() + height, b);
            ctx.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer, label, getX() + width / 2, getY() + (height - 8) / 2, 0xFFFFFFFF);
        }
        @id86240433 (@Override) public void onClick(double mx, double my) { action.run(); }
    }
}
