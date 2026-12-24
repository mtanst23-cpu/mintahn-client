package com.mintahn.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin extends Screen {
    protected HandledScreenMixin(Text title) { super(title); }

    @Inject(method = "render", at = @At("TAIL"))
    private void mintahn$renderInventoryWatermark(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        String mark = "_Mintahn";
        int x = this.width - this.textRenderer.getWidth(mark) - 6;
        int y = this.height - this.textRenderer.fontHeight - 6;
        ctx.drawTextWithShadow(this.textRenderer, mark, x, y, 0xFFFFFFFF);
    }
}
