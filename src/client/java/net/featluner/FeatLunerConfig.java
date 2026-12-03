package net.featluner;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Dependency-free client configuration with conservative defaults. */
public final class FeatLunerConfig {
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("featluner.properties");
    private static final Properties VALUES = new Properties();

    public static boolean disableViewBobbing = false;
    public static boolean disableAmbientOcclusion = false;
    /** -1 leaves Minecraft's value unchanged; 0..7 overrides it. */
    public static int biomeBlendRadius = -1;

    private FeatLunerConfig() {}

    public static void load() {
        VALUES.clear();
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            if (Files.notExists(CONFIG_PATH)) save();

            try (InputStream input = Files.newInputStream(CONFIG_PATH)) {
                VALUES.load(input);
            }

            disableViewBobbing = Boolean.parseBoolean(
                    VALUES.getProperty("disableViewBobbing", "false"));
            disableAmbientOcclusion = Boolean.parseBoolean(
                    VALUES.getProperty("disableAmbientOcclusion", "false"));
            biomeBlendRadius = parseBiomeBlendRadius(
                    VALUES.getProperty("biomeBlendRadius", "-1"));
        } catch (IOException exception) {
            System.err.println("[FeatLuner] Could not load config: " + exception.getMessage());
        }
    }

    public static void save() {
        VALUES.setProperty("disableViewBobbing", Boolean.toString(disableViewBobbing));
        VALUES.setProperty("disableAmbientOcclusion", Boolean.toString(disableAmbientOcclusion));
        VALUES.setProperty("biomeBlendRadius", Integer.toString(biomeBlendRadius));
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (OutputStream output = Files.newOutputStream(CONFIG_PATH)) {
                VALUES.store(output, "FeatLuner client performance settings");
            }
        } catch (IOException exception) {
            System.err.println("[FeatLuner] Could not save config: " + exception.getMessage());
        }
    }

    private static int parseBiomeBlendRadius(String value) {
        try {
            int parsed = Integer.parseInt(value.trim());
            return parsed >= -1 && parsed <= 7 ? parsed : -1;
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }
}
