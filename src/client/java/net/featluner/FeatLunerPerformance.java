package net.featluner;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

public class FeatLunerPerformance {
    public static void applyZeroLagSettings() {
        Minecraft client = Minecraft.getInstance();
        if (client == null) return;
        
        Options options = client.options;

        try {
            options.bobView().set(false);
            options.ambientOcclusion().set(false);
            options.biomeBlendRadius().set(0);
        } catch (Throwable e) {
            // Safe fallback if target methods differ in this layout
        }

        System.out.println("[FeatLuner] Zero-Lag performance adjustments initialized.");
    }
}
