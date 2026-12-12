package dev.coolerrain.platform.services;

import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

public interface IPlatformHelper {
    Supplier<SoundEvent> registerSound(String name);
}