package com.mintahn.client.gui;

import com.mintahn.client.config.HudElement;
import com.mintahn.client.config.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class LunarMenuScreen extends Screen {
    public LunarMenuScreen() {
        super(Text.literal("Mintahn Client"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int y = this.height / 2 - 90;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("✎ Chỉnh vị trí HUD (Kéo-thả)"), btn -> {
            if (this.client != null) this.client.setScreen(new HudEditorScreen(this));
        }).dimensions(centerX - 105, y, 210, 22).build());

        y += 28;
        int col = 0;
        for (HudElement el : ModConfig.INSTANCE.elements.values()) {
            int bx = centerX - 105 + (col * 108);
            this.addDrawableChild(ButtonWidget.builder(
                    Text.literal(el.name + ": " + (el.enabled ? "BẬT" : "TẮT")),
                    btn -> {
                        el.enabled = !el.enabled;
                        btn.setMessage(Text.literal(el.name + ": " + (el.enabled ? "BẬT" : "TẮT")));
                        ModConfig.save();
                    }
            ).dimensions(bx, y, 102, 20).build());
            col++;
            if (col == 2) { col = 0; y += 24; }
        }
        if (col == 1) y += 24;

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Tự động chạy: " + (ModConfig.INSTANCE.toggleSprint ? "BẬT" : "TẮT")),
                btn -> {
                    ModConfig.INSTANCE.toggleSprint = !ModConfig.INSTANCE.toggleSprint;
                    btn.setMessage(Text.literal("Tự động chạy: " + (ModConfig.INSTANCE.toggleSprint ? "BẬT" : "TẮT")));
                    ModConfig.save();
                }
        ).dimensions(centerX - 105, y + 6, 102, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Sáng tối đa: " + (ModConfig.INSTANCE.fullbright ? "BẬT" : "TẮT")),
                btn -> {
                    ModConfig.INSTANCE.fullbright = !ModConfig.INSTANCE.fullbright;
                    btn.setMessage(Text.literal("Sáng tối đa: " + (ModConfig.INSTANCE.fullbright ? "BẬT" : "TẮT")));
                    ModConfig.save();
                }
        ).dimensions(centerX + 3, y + 6, 102, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Đóng"), btn -> this.close())
                .dimensions(centerX - 50, y + 36, 100, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, this.width, this.height, 0x70000000);
        int cx = this.width / 2;
        int cy = this.height / 2;
        ctx.fill(cx - 120, cy - 115, cx + 120, cy + 100, 0xE6121212);
        ctx.drawBorder(cx - 120, cy - 115, 240, 215, 0x80FFFFFF);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "§f§lMINTAHN CLIENT", cx, cy - 108, 0xFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
