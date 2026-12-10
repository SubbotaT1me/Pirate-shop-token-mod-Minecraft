package com.subbotat1me.token;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class PirateConfigScreen {
    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("pstoken_mod.configuration.title"));

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(Component.translatable("pstoken_mod.configuration.general"));

        general.addEntry(entryBuilder.startIntField(
                        Component.translatable("pstoken_mod.configuration.chance"),
                        Config.PIRATE_CHANCE)
                .setDefaultValue(10000)
                .setMin(1)
                .setMax(1000000)
                .setTooltip(Component.translatable("pstoken_mod.configuration.chance.tooltip"))
                .setSaveConsumer(newValue -> Config.PIRATE_CHANCE = newValue)
                .build());

        builder.setSavingRunnable(() -> {
            Config.save();
        });

        return builder.build();
    }
}