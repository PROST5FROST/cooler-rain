package dev.coolerrain.sound;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public record SoundProfile(
        SoundEvent sound,
        SoundSource source,
        float volume,
        float pitch,
        boolean attenuate
) {}