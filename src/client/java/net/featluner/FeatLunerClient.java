package net.featluner;

import net.fabricmc.api.ClientModInitializer;

public final class FeatLunerClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        FeatLunerConfig.load();
        FeatLunerPerformance.applyConfiguredSettings();
        System.out.println("[FeatLuner] Client initialized. Config: config/featluner.properties");
    }
}
