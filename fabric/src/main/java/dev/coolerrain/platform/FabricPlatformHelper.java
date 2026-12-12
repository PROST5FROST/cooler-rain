package dev.coolerrain.platform;

import dev.coolerrain.CoolerRain;
import dev.coolerrain.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public class FabricPlatformHelper implements IPlatformHelper {
    @Override
    public Supplier<SoundEvent> registerSound(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(CoolerRain.MOD_ID, name);
        SoundEvent soundEvent = SoundEvent.createVariableRangeEvent(id);
        Registry.register(BuiltInRegistries.SOUND_EVENT, id, soundEvent);
        return () -> soundEvent;
    }
}
