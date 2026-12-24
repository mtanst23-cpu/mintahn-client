package com.mintahn.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin(Text title) { super(title); }

    @Inject(method = "render", at = @At("TAIL"))
    private void mintahn$renderWatermark(DrawContext ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ctx.drawCenteredTextWithShadow(this.textRenderer, "§f_Mintahn", this.width / 2, this.height / 4 + 38, 0xFFFFFF);
    }
}
