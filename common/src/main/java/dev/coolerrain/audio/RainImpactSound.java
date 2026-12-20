package dev.coolerrain.audio;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public record RainImpactSound(
        SoundEvent sound,
        SoundSource source,
        float volume,
        float pitch,
        boolean attenuate
) {}