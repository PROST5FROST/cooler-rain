package dev.coolerrain;

import dev.coolerrain.audio.RainSoundCache;
import dev.coolerrain.audio.RainSoundEvents;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;

public class CoolerRainFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
            RainSoundCache.clearCache();
        });
        RainSoundEvents.init();
    }
}
