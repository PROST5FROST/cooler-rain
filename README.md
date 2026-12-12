## Cooler Rain
Cooler Rain is a lightweight, community-oriented mod and more optimized alternative to Cool Rain mod for both Neoforge & Fabric loaders.

## What it does
 - Adds ambient sounds to rain, depending on type of block(Metal, fabric, water, lava, etc..)
 - Adds tags to identify blocks (Yes, you can write some datapacks for adding support to other blocks)

## Optimization
Block lookups are cached using Fastutil's "Reference2ObjectOpenHashMap" query config lists or re-check block tags over and over again. And also. The mod uses @WrapOperation instead of @Redirect so other mods can work freely :)
And if you want to skip the technical details, basically my version runs about 4 times faster.

Cool Rain mod:
![Replace this with a description](https://cdn.modrinth.com/data/cached_images/c74636d487de4704fbcc29233141bf890b1b4886.png)

Cooler Rain mod:
![Replace this with a description](https://cdn.modrinth.com/data/cached_images/7476e3766443bbc5a83fdfce465c477a0b351c43.png)

(Performance may vary depending on your hardware and OS)

## Credits & License 
- Code: LGPL-3.0
- Assets: CC0 1.0 Universal
- Credits: JaizYT(For original idea & CC0 assets), VioletBloom (French translation), LicoriceTapes (carpet detection)
