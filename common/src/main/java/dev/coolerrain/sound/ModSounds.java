package dev.coolerrain.sound;

import dev.coolerrain.platform.Services;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public class ModSounds {
    public static final Supplier<SoundEvent> RAIN_METAL = registerSound("rain_metal");
    public static final Supplier<SoundEvent> RAIN_GLASS = registerSound("rain_glass");
    public static final Supplier<SoundEvent> RAIN_FABRIC = registerSound("rain_fabric");
    public static final Supplier<SoundEvent> RAIN_FOLIAGE = registerSound("rain_foliage");
    public static final Supplier<SoundEvent> RAIN_WATER = registerSound("rain_water");
    public static final Supplier<SoundEvent> RAIN_LAVA = registerSound("rain_lava");
    public static final Supplier<SoundEvent> RAIN_AMETHYST = registerSound("rain_amethyst");
    public static final Supplier<SoundEvent> RAIN_NOTEBLOCK = registerSound("rain_noteblock");

    private static Supplier<SoundEvent> registerSound(String name) {
        return Services.PLATFORM.registerSound(name);
    }

    public static void init() {}
}
