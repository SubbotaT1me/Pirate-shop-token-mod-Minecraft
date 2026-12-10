package com.subbotat1me.token;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;


@EventBusSubscriber(modid = PirateShopTokenAnimation.MODID, value = Dist.CLIENT)
public class PirateShopTokenAnimationClient {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        // В 26.4 isClientSide() - это метод, он работает
        if (event.getEntity().level().isClientSide()) {
            var state = event.getLevel().getBlockState(event.getPos());
            if (state.is(Blocks.CHEST) || state.is(Blocks.BARREL) || state.is(Blocks.ENDER_CHEST) || state.is(BlockTags.SHULKER_BOXES)) {
                int chance = Config.PIRATE_CHANCE.get();
                if (event.getEntity().getRandom().nextInt(chance) == 0) {
                    PirateAnimationManager.start();
                }
            }
        }
    }

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerBelow(
                VanillaGuiLayers.HOTBAR,
                Identifier.fromNamespaceAndPath(PirateShopTokenAnimation.MODID, "pirate_overlay"),
                graphics -> PirateAnimationManager.render(graphics)
        );
    }
}