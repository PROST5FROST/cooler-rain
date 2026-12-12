package dev.coolerrain;

import dev.coolerrain.logic.CoolerRainLogic;
import dev.coolerrain.platform.NeoForgePlatformHelper;
import dev.coolerrain.sound.ModSounds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TagsUpdatedEvent;

@Mod(CoolerRain.MOD_ID)
public class CoolerRainNeoforge {
    public CoolerRainNeoforge(IEventBus eventBus) {
        NeoForgePlatformHelper.SOUNDS.register(eventBus);
        ModSounds.init();
        NeoForge.EVENT_BUS.addListener((TagsUpdatedEvent event) -> {
            CoolerRainLogic.clearCache();
        });
    }
}