package net.featluner;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

/**
 * Applies only explicitly enabled options.
 * This foundation does not promise a fixed FPS gain on every system.
 */
public final class FeatLunerPerformance {
    private FeatLunerPerformance() {}

    public static void applyConfiguredSettings() {
        Minecraft client = Minecraft.getInstance();
        if (client == null) {
            System.err.println("[FeatLuner] Minecraft client unavailable; settings were not applied.");
            return;
        }

        Options options = client.options;
        try {
            if (FeatLunerConfig.disableViewBobbing) {
                options.bobView().set(false);
            }
            if (FeatLunerConfig.disableAmbientOcclusion) {
                options.ambientOcclusion().set(false);
            }
            if (FeatLunerConfig.biomeBlendRadius >= 0) {
                options.biomeBlendRadius().set(FeatLunerConfig.biomeBlendRadius);
            }
            System.out.println("[FeatLuner] Configured settings applied.");
        } catch (RuntimeException exception) {
            System.err.println("[FeatLuner] A setting could not be applied: "
                    + exception.getMessage());
        }
    }
}
