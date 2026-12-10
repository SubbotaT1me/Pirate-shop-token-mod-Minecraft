package com.subbotat1me.token;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;

public class PirateAnimationManager {
    public static boolean isActive = false;
    private static long startTime = 0;
    private static final int TOTAL_FRAMES = 240;
    private static final long DURATION_MS = 10000;

    public static void start() {
        if (isActive) return;
        isActive = true;
        startTime = System.currentTimeMillis();

        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.playNotifySound(
                    PirateShopTokenAnimation.TOKEN_GETTING_SOUND,
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
    }

    public static void render(GuiGraphics graphics) {
        if (!isActive) return;

        long elapsed = System.currentTimeMillis() - startTime;
        if (elapsed < 100) return;
        if (elapsed >= DURATION_MS) {
            isActive = false;
            return;
        }

        int frameIndex = (int) (((elapsed - 100) * TOTAL_FRAMES) / (DURATION_MS - 100));
        if (frameIndex < 1) frameIndex = 1;
        if (frameIndex >= TOTAL_FRAMES) frameIndex = TOTAL_FRAMES - 1;

        String fileName = String.format("frame_%03d", frameIndex);
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                PirateShopTokenAnimation.MODID,
                "textures/gui/pirate/" + fileName + ".png"
        );

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();

        // Принудительно включаем блендинг для альфа-канала (фикс бага 1.21.1)
        com.mojang.blaze3d.systems.RenderSystem.enableBlend();
        com.mojang.blaze3d.systems.RenderSystem.defaultBlendFunc();

        graphics.blit(texture, 0, 0, 0, 0, width, height, width, height);

        com.mojang.blaze3d.systems.RenderSystem.disableBlend();
    }
}