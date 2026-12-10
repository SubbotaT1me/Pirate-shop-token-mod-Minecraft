package com.subbotat1me.token;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class PirateAnimationManager {
    public static boolean isActive = false;
    private static long startTime = 0;

    private static final int TOTAL_FRAMES = 240;
    private static final long DURATION_MS = 10000;
    private static final long START_DELAY_MS = 100;

    public static void start() {

        if (isActive) return;

        isActive = true;
        startTime = System.currentTimeMillis();

        if (Minecraft.getInstance().player != null) {
            Minecraft.getInstance().player.playNotifySound(
                    PirateShopTokenAnimation.TOKEN_GETTING_SOUND.get(),
                    SoundSource.PLAYERS,
                    1.0F,
                    1.0F
            );
        }
    }

    public static void render(GuiGraphics graphics) {
        if (!isActive) return;

        long elapsed = System.currentTimeMillis() - startTime;

        if (elapsed < START_DELAY_MS) return;

        if (elapsed >= DURATION_MS) {
            isActive = false;
            return;
        }

        int frameIndex = (int) (((elapsed - START_DELAY_MS) * TOTAL_FRAMES) / (DURATION_MS - START_DELAY_MS));

        if (frameIndex < 1) frameIndex = 1;
        if (frameIndex >= TOTAL_FRAMES) frameIndex = TOTAL_FRAMES - 1;

        String fileName = String.format("frame_%03d", frameIndex);
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                PirateShopTokenAnimation.MODID,
                "textures/gui/pirate/" + fileName + ".png"
        );

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();

        com.mojang.blaze3d.systems.RenderSystem.disableDepthTest();
        com.mojang.blaze3d.systems.RenderSystem.depthMask(false);
        com.mojang.blaze3d.systems.RenderSystem.enableBlend();
        com.mojang.blaze3d.systems.RenderSystem.blendFuncSeparate(
                com.mojang.blaze3d.platform.GlStateManager.SourceFactor.SRC_ALPHA,
                com.mojang.blaze3d.platform.GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                com.mojang.blaze3d.platform.GlStateManager.SourceFactor.ONE,
                com.mojang.blaze3d.platform.GlStateManager.DestFactor.ZERO
        );
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        graphics.blit(texture, 0, 0, 0, 0, width, height, width, height);

        com.mojang.blaze3d.systems.RenderSystem.depthMask(true);
        com.mojang.blaze3d.systems.RenderSystem.defaultBlendFunc();
        com.mojang.blaze3d.systems.RenderSystem.enableDepthTest();
        com.mojang.blaze3d.systems.RenderSystem.disableBlend();
        com.mojang.blaze3d.systems.RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }
}