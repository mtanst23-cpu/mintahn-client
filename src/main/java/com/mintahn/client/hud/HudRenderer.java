package com.mintahn.client.hud;

import com.mintahn.client.config.HudElement;
import com.mintahn.client.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;

public class HudRenderer {
    private static final int BG_COLOR = 0x80101010;
    private static final int BORDER_COLOR = 0x60FFFFFF;
    private static final int TEXT_COLOR = 0xFFFFFFFF;

    public static void renderAll(DrawContext ctx, boolean previewMode) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        TextRenderer tr = mc.textRenderer;

        for (HudElement el : ModConfig.INSTANCE.elements.values()) {
            if (!el.enabled && !previewMode) continue;
            if (previewMode) {
                ctx.fill(el.x - 1, el.y - 1, el.x + el.width + 1, el.y + el.height + 1, el.enabled ? 0x4000FFAA : 0x40FF4444);
            }
            switch (el.id) {
                case "fps" -> drawBox(ctx, tr, el, "FPS: " + mc.getCurrentFps());
                case "cps" -> drawBox(ctx, tr, el, "CPS: " + CpsTracker.getLeftCps() + " | " + CpsTracker.getRightCps());
                case "ping" -> {
                    int ping = 0;
                    if (mc.getNetworkHandler() != null) {
                        PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                        if (entry != null) ping = entry.getLatency();
                    }
                    drawBox(ctx, tr, el, "Ping: " + ping + "ms");
                }
                case "coords" -> {
                    String pos = String.format("X:%d Y:%d Z:%d", (int) mc.player.getX(), (int) mc.player.getY(), (int) mc.player.getZ());
                    drawBox(ctx, tr, el, pos);
                }
                case "keystrokes" -> drawKeystrokes(ctx, tr, mc, el);
                case "armor" -> drawArmor(ctx, tr, mc, el);
                case "potions" -> drawPotions(ctx, tr, mc, el);
            }
        }
    }

    private static void drawBox(DrawContext ctx, TextRenderer tr, HudElement el, String text) {
        int w = Math.max(55, tr.getWidth(text) + 12);
        el.width = w;
        el.height = 18;
        ctx.fill(el.x, el.y, el.x + w, el.y + 18, BG_COLOR);
        ctx.drawBorder(el.x, el.y, w, 18, BORDER_COLOR);
        ctx.drawTextWithShadow(tr, text, el.x + 6, el.y + 5, TEXT_COLOR);
    }

    private static void drawKeystrokes(DrawContext ctx, TextRenderer tr, MinecraftClient mc, HudElement el) {
        el.width = 74;
        el.height = 74;
        drawKey(ctx, tr, el.x + 25, el.y, 24, 22, "W", mc.options.forwardKey.isPressed());
        drawKey(ctx, tr, el.x, el.y + 24, 24, 22, "A", mc.options.leftKey.isPressed());
        drawKey(ctx, tr, el.x + 25, el.y + 24, 24, 22, "S", mc.options.backKey.isPressed());
        drawKey(ctx, tr, el.x + 50, el.y + 24, 24, 22, "D", mc.options.rightKey.isPressed());
        drawKey(ctx, tr, el.x, el.y + 48, 36, 22, "LMB", mc.options.attackKey.isPressed());
        drawKey(ctx, tr, el.x + 38, el.y + 48, 36, 22, "RMB", mc.options.useKey.isPressed());
    }

    private static void drawKey(DrawContext ctx, TextRenderer tr, int x, int y, int w, int h, String label, boolean pressed) {
        ctx.fill(x, y, x + w, y + h, pressed ? 0xC0FFFFFF : BG_COLOR);
        ctx.drawBorder(x, y, w, h, BORDER_COLOR);
        int tx = x + (w - tr.getWidth(label)) / 2;
        ctx.drawText(tr, label, tx, y + 7, pressed ? 0xFF000000 : TEXT_COLOR, !pressed);
    }

    private static void drawArmor(DrawContext ctx, TextRenderer tr, MinecraftClient mc, HudElement el) {
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int yOff = 0;
        for (EquipmentSlot slot : slots) {
            ItemStack stack = mc.player.getEquippedStack(slot);
            if (!stack.isEmpty()) {
                ctx.drawItem(stack, el.x, el.y + yOff);
                int max = stack.getMaxDamage();
                if (max > 0) {
                    int dur = max - stack.getDamage();
                    ctx.drawTextWithShadow(tr, dur + "/" + max, el.x + 20, el.y + yOff + 4, TEXT_COLOR);
                }
                yOff += 17;
            }
        }
        el.width = 80;
        el.height = Math.max(18, yOff);
    }

    private static void drawPotions(DrawContext ctx, TextRenderer tr, MinecraftClient mc, HudElement el) {
        int yOff = 0;
        for (StatusEffectInstance eff : mc.player.getStatusEffects()) {
            String name = eff.getEffectType().value().getName().getString();
            int sec = eff.getDuration() / 20;
            String txt = name + " " + (sec / 60) + ":" + String.format("%02d", sec % 60);
            ctx.fill(el.x, el.y + yOff, el.x + tr.getWidth(txt) + 8, el.y + yOff + 14, BG_COLOR);
            ctx.drawTextWithShadow(tr, txt, el.x + 4, el.y + yOff + 3, TEXT_COLOR);
            yOff += 16;
        }
        el.height = Math.max(18, yOff);
    }
}
