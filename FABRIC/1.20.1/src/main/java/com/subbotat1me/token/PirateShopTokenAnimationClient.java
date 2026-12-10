package com.subbotat1me.token;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class PirateShopTokenAnimationClient implements ClientModInitializer {
    private static boolean wasRightClickPressed = false;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> {
            PirateAnimationManager.render(guiGraphics);
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean isPressed = client.options.keyUse.isDown();

            if (isPressed && !wasRightClickPressed) {
                HitResult hit = client.hitResult;
                if (hit != null && hit.getType() == HitResult.Type.BLOCK) {
                    BlockHitResult blockHit = (BlockHitResult) hit;
                    var state = client.level.getBlockState(blockHit.getBlockPos());

                    if (state.is(Blocks.CHEST) || state.is(Blocks.BARREL) || state.is(Blocks.ENDER_CHEST) || state.is(BlockTags.SHULKER_BOXES)) {
                        int chance = Config.PIRATE_CHANCE;
                        if (client.player.getRandom().nextInt(chance) == 0) {
                            PirateAnimationManager.start();
                        }
                    }
                }
            }
            wasRightClickPressed = isPressed;
        });
    }
}