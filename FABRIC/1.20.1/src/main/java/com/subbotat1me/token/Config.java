package com.subbotat1me.token;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Config {
    public static int PIRATE_CHANCE = 10000;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = new File(FabricLoader.getInstance().getConfigDir().toFile(), "pstoken_mod.json");

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                ConfigData data = GSON.fromJson(reader, ConfigData.class);
                if (data != null) {
                    PIRATE_CHANCE = data.pirateChance;
                }
            } catch (IOException e) {
                PirateShopTokenAnimation.LOGGER.error("Failed to load config", e);
            }
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            ConfigData data = new ConfigData();
            data.pirateChance = PIRATE_CHANCE;
            GSON.toJson(data, writer);
        } catch (IOException e) {
            PirateShopTokenAnimation.LOGGER.error("Failed to save config", e);
        }
    }

    private static class ConfigData {
        int pirateChance = 10000;
    }
}