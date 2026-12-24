package com.mintahn.client.gui;

import com.mintahn.client.config.HudElement;
import com.mintahn.client.config.ModConfig;
import com.mintahn.client.hud.HudRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class HudEditorScreen extends Screen {
    private final Screen parent;
    private HudElement dragging = null;
    private int dragOffsetX, dragOffsetY;

    public HudEditorScreen(Screen parent) {
        super(Text.literal("Chỉnh vị trí HUD"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Xong & Lưu"), btn -> {
            ModConfig.save();
            if (this.client != null) this.client.setScreen(parent);
        }).dimensions(this.width / 2 - 45, this.height - 32, 90, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, this.width, this.height, 0x45000000);
        HudRenderer.renderAll(ctx, true);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "Kéo-thả các ô HUD để đổi vị trí", this.width / 2, 10, 0xFFFFFF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (HudElement el : ModConfig.INSTANCE.elements.values()) {
                if (mouseX >= el.x && mouseX <= el.x + el.width && mouseY >= el.y && mouseY <= el.y + el.height) {
                    dragging = el;
                    dragOffsetX = (int) mouseX - el.x;
                    dragOffsetY = (int) mouseY - el.y;
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging != null) {
            dragging.x = (int) mouseX - dragOffsetX;
            dragging.y = (int) mouseY - dragOffsetY;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (dragging != null) {
            dragging = null;
            ModConfig.save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
