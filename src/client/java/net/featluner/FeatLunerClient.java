package net.featluner;
import net.fabricmc.api.ClientModInitializer;
public class FeatLunerClient implements ClientModInitializer {
 @Override public void onInitializeClient() {
 FeatLunerPerformance.applyZeroLagSettings();
 }
}
