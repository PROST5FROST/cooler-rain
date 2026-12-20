package dev.coolerrain;

import dev.coolerrain.audio.RainSoundEvents;
import dev.coolerrain.platform.ForgePlatformHelper;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CoolerRain.MOD_ID)
public class CoolerRainForge {
    public CoolerRainForge() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ForgePlatformHelper.SOUNDS.register(modBus);
        RainSoundEvents.init();
    }
}