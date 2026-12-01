package dev.anvilcraft.kubejs.recipe.celestial;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.dubhe.anvilcraft.block.entity.celestial.SpecialCelestialBodyRecipe;

import java.util.List;

/**
 * 特殊天体配方资源字段结构，对应 {@link SpecialCelestialBodyRecipe} 的 {@code resources} 字段。
 */
public record SpecialCelestialResources(
    List<SpecialCelestialBodyRecipe.WeightedEntry> minerals,
    List<SpecialCelestialBodyRecipe.WeightedEntry> fluids,
    List<SpecialCelestialBodyRecipe.WeightedEntry> biologicalItems,
    List<SpecialCelestialBodyRecipe.WeightedEntry> biologicalFluids,
    List<SpecialCelestialBodyRecipe.WeightedEntry> offerings,
    List<SpecialCelestialBodyRecipe.DemandEntry> templeBlessings,
    List<SpecialCelestialBodyRecipe.DemandEntry> templePunishments
) {
    public static final Codec<SpecialCelestialResources> CODEC = RecordCodecBuilder.create(ins -> ins.group(
        SpecialCelestialBodyRecipe.WeightedEntry.CODEC.listOf().optionalFieldOf("minerals", List.of())
            .forGetter(SpecialCelestialResources::minerals),
        SpecialCelestialBodyRecipe.WeightedEntry.CODEC.listOf().optionalFieldOf("fluids", List.of())
            .forGetter(SpecialCelestialResources::fluids),
        SpecialCelestialBodyRecipe.WeightedEntry.CODEC.listOf().optionalFieldOf("biological_items", List.of())
            .forGetter(SpecialCelestialResources::biologicalItems),
        SpecialCelestialBodyRecipe.WeightedEntry.CODEC.listOf().optionalFieldOf("biological_fluids", List.of())
            .forGetter(SpecialCelestialResources::biologicalFluids),
        SpecialCelestialBodyRecipe.WeightedEntry.CODEC.listOf().optionalFieldOf("offerings", List.of())
            .forGetter(SpecialCelestialResources::offerings),
        SpecialCelestialBodyRecipe.DemandEntry.CODEC.listOf().optionalFieldOf("temple_blessings", List.of())
            .forGetter(SpecialCelestialResources::templeBlessings),
        SpecialCelestialBodyRecipe.DemandEntry.CODEC.listOf().optionalFieldOf("temple_punishments", List.of())
            .forGetter(SpecialCelestialResources::templePunishments)
    ).apply(ins, SpecialCelestialResources::new));
}
