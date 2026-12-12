package dev.coolerrain.logic;

import dev.coolerrain.CoolerRain;
import dev.coolerrain.sound.ModSounds;
import dev.coolerrain.sound.SoundProfile;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;


public class CoolerRainLogic {
    private static final Reference2ObjectOpenHashMap<Block, SoundProfile> CACHE = new Reference2ObjectOpenHashMap<>();

    public static final TagKey<Block> METAL = tag("metal");
    public static final TagKey<Block> GLASS = tag("glass");
    public static final TagKey<Block> FABRIC = tag("fabric");
    public static final TagKey<Block> FOLIAGE = tag("foliage");
    public static final TagKey<Block> WATER = tag("water");
    public static final TagKey<Block> LAVA = tag("lava");
    public static final TagKey<Block> AMETHYST = tag("amethyst");
    public static final TagKey<Block> NOTEBLOCK = tag("noteblock");

    public static final SoundProfile PROFILE_DEFAULT = new SoundProfile(SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 0.2f, 1.0f, false);

    public static SoundProfile PROFILE_METAL;
    public static SoundProfile PROFILE_GLASS;
    public static SoundProfile PROFILE_FABRIC;
    public static SoundProfile PROFILE_FOLIAGE;
    public static SoundProfile PROFILE_WATER;
    public static SoundProfile PROFILE_LAVA;
    public static SoundProfile PROFILE_AMETHYST;
    public static SoundProfile PROFILE_NOTEBLOCK;

    public static void initProfiles() {
        PROFILE_METAL = new SoundProfile(ModSounds.RAIN_METAL.get(), SoundSource.WEATHER, 0.5f, 1.0f, true);
        PROFILE_GLASS = new SoundProfile(ModSounds.RAIN_GLASS.get(), SoundSource.WEATHER,0.5f, 1.0f, true);
        PROFILE_FABRIC = new SoundProfile(ModSounds.RAIN_FABRIC.get(), SoundSource.WEATHER,0.75f, 1.0f, true);
        PROFILE_FOLIAGE = new SoundProfile(ModSounds.RAIN_FOLIAGE.get(), SoundSource.WEATHER,0.5f, 1.0f, true);
        PROFILE_WATER = new SoundProfile(ModSounds.RAIN_WATER.get(), SoundSource.WEATHER,0.175f, 1.0f, true);
        PROFILE_LAVA = new SoundProfile(ModSounds.RAIN_LAVA.get(), SoundSource.WEATHER,0.2f, 1.0f, true);
        PROFILE_AMETHYST = new SoundProfile(ModSounds.RAIN_AMETHYST.get(), SoundSource.WEATHER,0.3f, 1.0f, false);
        PROFILE_NOTEBLOCK = new SoundProfile(ModSounds.RAIN_NOTEBLOCK.get(), SoundSource.WEATHER,0.2f, 1.0f, false);
    }


    public static void clearCache() {
        CACHE.clear();
    }

    private static TagKey<Block> tag(String name) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(CoolerRain.MOD_ID, name));
    }

    private static SoundProfile resolve(BlockState blockState) {
        if (blockState.is(METAL)) return PROFILE_METAL;
        if (blockState.is(GLASS)) return PROFILE_GLASS;
        if (blockState.is(FABRIC)) return PROFILE_FABRIC;
        if (blockState.is(FOLIAGE)) return PROFILE_FOLIAGE;
        if (blockState.is(WATER)) return PROFILE_WATER;
        if (blockState.is(LAVA)) return PROFILE_LAVA;
        if (blockState.is(AMETHYST)) return PROFILE_AMETHYST;
        if (blockState.is(NOTEBLOCK)) return PROFILE_NOTEBLOCK;
        return PROFILE_DEFAULT;
    }

    public static SoundProfile getProfile(BlockState state) {
        Block block = state.getBlock();
        SoundProfile profile = CACHE.get(block);
        if (profile == null) {
            if (PROFILE_METAL == null) {
                initProfiles();
            }
            profile = resolve(state);
            CACHE.put(block, profile);
        }
        return profile;
    }
}
