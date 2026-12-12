Оpackage com.arkanixx;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.*;

public class ItemOverlays {
    public static void render(DrawContext ctx) {
        if (!Config.INSTANCE.itemOverlays) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        ItemStack main = mc.player.getMainHandStack();
        if (main.isEmpty()) return;

        String txt = null;
        if (main.getItem() instanceof BowItem || main.getItem() instanceof CrossbowItem) {
            int arrows = 0;
            for (int i = 0; i < 36; i++) {
                ItemStack st = mc.player.getInventory().getStack(i);
                if (st.getItem() == Items.ARROW || st.getItem() == Items.SPECTRAL_ARROW) arrows += st.getCount();
            }
            txt = "Arrows: " + arrows;
        } else if (main.getItem() instanceof FireworkRocketItem) {
            int fw = 0;
            for (int i = 0; i < 36; i++) if (mc.player.getInventory().getStack(i).getItem() == Items.FIREWORK_ROCKET) fw += mc.player.getInventory().getStack(i).getCount();
            txt = "Firework: " + fw;
        } else if (main.getItem() == Items.FLINT_AND_STEEL) {
            int tnt = 0;
            for (int i = 0; i < 36; i++) if (mc.player.getInventory().getStack(i).getItem() == Items.TNT) tnt += mc.player.getInventory().getStack(i).getCount();
            txt = "TNT: " + tnt;
        }
        if (txt != null) {
            int w = mc.getWindow().getScaledWidth();
            int h = mc.getWindow().getScaledHeight();
            ctx.drawTextWithShadow(mc.textRenderer, txt, w - 80, h - 40, 0xFFFFFFFF);
        }
    }
}
