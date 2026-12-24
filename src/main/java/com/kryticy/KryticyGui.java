package com.kryticy;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class KryticyGui extends Screen {
    public KryticyGui() { super(Text.literal("Kryticy")); }

    @Override
    public void render(DrawContext ctx, int mx, int my, float d) {
        renderBackground(ctx, mx, my, d);
        ctx.drawTextWithShadow(textRenderer, "Kryticy Client", 20, 20, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer,
            "Sprint: " + (KryticyClient.sprint ? "ON" : "OFF"), 20, 50, 0xFFFFFF);
        ctx.drawTextWithShadow(textRenderer,
            "Fullbright: " + (KryticyClient.fullbright ? "ON" : "OFF"), 20, 70, 0xFFFFFF);
        ctx.drawTextWithShadow(textRenderer,
            "Aim: " + (KryticyClient.aim ? "ON" : "OFF"), 20, 90, 0xFFFFFF);
        super.render(ctx, mx, my, d);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int b) {
        if (mx > 20 && mx < 120) {
            if (my > 45 && my < 60) KryticyClient.sprint = !KryticyClient.sprint;
            if (my > 65 && my < 80) KryticyClient.fullbright = !KryticyClient.fullbright;
            if (my > 85 && my < 100) KryticyClient.aim = !KryticyClient.aim;
        }
        return super.mouseClicked(mx, my, b);
    }

    @Override
    public boolean shouldPause() { return false; }
}
