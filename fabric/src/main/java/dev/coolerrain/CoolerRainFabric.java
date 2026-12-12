package dev.coolerrain;

import dev.coolerrain.logic.CoolerRainLogic;
import dev.coolerrain.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;

public class CoolerRainFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> {
            CoolerRainLogic.clearCache();
        });
        ModSounds.init();
    }
}
