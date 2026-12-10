package com.subbotat1me.token;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PirateShopTokenAnimation implements ModInitializer {
	public static final String MODID = "pstoken_mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

	public static final SoundEvent TOKEN_GETTING_SOUND = SoundEvent.createVariableRangeEvent(
			ResourceLocation.fromNamespaceAndPath(MODID, "token_getting")
	);

	@Override
	public void onInitialize() {
		Registry.register(BuiltInRegistries.SOUND_EVENT, ResourceLocation.fromNamespaceAndPath(MODID, "token_getting"), TOKEN_GETTING_SOUND);
		Config.load();
	}
}