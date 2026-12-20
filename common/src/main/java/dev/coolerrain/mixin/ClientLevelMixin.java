package dev.coolerrain.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.coolerrain.audio.RainSoundCache;
import dev.coolerrain.audio.RainImpactSound;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WeatherEffectRenderer.class)
public class ClientLevelMixin {

    @WrapOperation(method = "tickRainParticles", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;playLocalSound(Lnet/minecraft/core/BlockPos;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"))
    private void onRainSound(
            ClientLevel level,
            BlockPos pos,
            SoundEvent vanillaSound,
            SoundSource source,
            float volume,
            float pitch,
            boolean distanceDelay,
            Operation<Void> original
    ) {
        BlockPos targetPos = pos.above();
        BlockState state = level.getBlockState(targetPos);
        if (state.isAir()) {
            targetPos = pos;
            state = level.getBlockState(pos);
        }
        RainImpactSound profile = RainSoundCache.getProfile(state);


        original.call(level, targetPos, profile.sound(), profile.source(), profile.volume(), profile.pitch(), false);
    }
}