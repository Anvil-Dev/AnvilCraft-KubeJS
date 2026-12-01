package dev.anvilcraft.kubejs.recipe;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import dev.anvilcraft.kubejs.recipe.celestial.SpecialCelestialResources;
import dev.anvilcraft.lib.v2.codec.CodecUtil;
import dev.anvilcraft.lib.v2.multiblock.dynamic.definition.MultiblockDefinition;
import dev.anvilcraft.lib.v2.recipe.outcome.IRecipeOutcome;
import dev.anvilcraft.lib.v2.recipe.predicate.IRecipePredicate;
import dev.anvilcraft.lib.v2.recipe.trigger.IRecipeTrigger;
import dev.anvilcraft.lib.v2.util.predicate.WeightedChanceBlockStates;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.recipe.result.RecipeResult;
import dev.dubhe.anvilcraft.api.recipe.result.modifier.IResultModifier;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialTravelData;
import dev.dubhe.anvilcraft.block.entity.celestial.LiquidCoverage;
import dev.dubhe.anvilcraft.recipe.LaserHitRecipe;
import dev.dubhe.anvilcraft.recipe.anvil.collision.BlockTransform;
import dev.dubhe.anvilcraft.recipe.anvil.outcome.ProduceHeat;
import dev.dubhe.anvilcraft.recipe.anvil.predicate.block.HasAnvil;
import dev.dubhe.anvilcraft.recipe.anvil.procedural.ProceduralProcessStep;
import dev.dubhe.anvilcraft.recipe.anvil.util.Distance;
import dev.dubhe.anvilcraft.recipe.celestial.PlanetResourceRecipe;
import dev.dubhe.anvilcraft.recipe.celestial.TempleDemandRecipe;
import dev.dubhe.anvilcraft.recipe.frost.FrostSmithingOption;
import dev.dubhe.anvilcraft.recipe.frost.IFrostMaterialPredicate;
import dev.dubhe.anvilcraft.recipe.mineral.AroundRequirement;
import dev.dubhe.anvilcraft.recipe.mineral.HeightRange;
import dev.dubhe.anvilcraft.recipe.mineral.MineralFountainHeat;
import dev.dubhe.anvilcraft.recipe.multiblock.ModifySpawnerAction;
import dev.dubhe.anvilcraft.recipe.multiblock.MultiblockUtil;
import dev.dubhe.anvilcraft.recipe.transform.NumericTagValuePredicate;
import dev.dubhe.anvilcraft.recipe.transform.TagModification;
import dev.dubhe.anvilcraft.recipe.transform.TransformOptions;
import dev.dubhe.anvilcraft.recipe.transform.TransformResult;
import dev.dubhe.anvilcraft.util.FluidStackPredicate;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentType;
import dev.latvian.mods.rhino.type.TypeInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.fluids.FluidStackTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

public class AnvilCraftRecipeComponents {
    private static final List<RecipeComponent<?>> COMPONENTS = new ArrayList<>();
    public static final List<RecipeComponent<?>> ALL_COMPONENTS = Collections.unmodifiableList(COMPONENTS);

    private static final Codec<List<FluidStackTemplate>> CAULDRON_TRANSFORMS_CODEC = Codec
        .either(FluidStackTemplate.CODEC, FluidStackTemplate.CODEC.listOf())
        .xmap(
            either -> either.map(List::of, Function.identity()),
            transforms -> transforms.size() == 1 ? Either.left(transforms.getFirst()) : Either.right(transforms)
        );

    private static final Codec<LiquidCoverage> LIQUID_COVERAGE_CODEC = Codec.STRING
        .xmap(LiquidCoverage::fromName, LiquidCoverage::getSerializedName);

    private static final Codec<ColorRGBA> ATMOSPHERE_COLOR_CODEC = Codec.STRING.comapFlatMap(
        value -> {
            if (!value.startsWith("#")) return DataResult.error(() -> "Not a color code: " + value);
            try {
                return DataResult.success(new ColorRGBA((int) Long.parseLong(value.substring(1), 16)));
            } catch (NumberFormatException exception) {
                return DataResult.error(() -> "Exception parsing color code: " + exception.getMessage());
            }
        },
        color -> String.format(Locale.ROOT, "#%08X", color.rgba())
    );

    public static final RecipeComponent<Identifier> IDENTIFIER = register(
        "identifier",
        Identifier.CODEC,
        Identifier.class
    );
    public static final RecipeComponent<IRecipeTrigger> TRIGGER = register(
        "trigger",
        IRecipeTrigger.CODEC,
        IRecipeTrigger.class
    );
    public static final RecipeComponent<IRecipePredicate<?>> RECIPE_PREDICATE = register(
        "recipe_predicate",
        IRecipePredicate.CODEC,
        IRecipePredicate.class
    );
    public static final RecipeComponent<IRecipeOutcome<?>> RECIPE_OUTCOME = register(
        "recipe_outcome",
        IRecipeOutcome.CODEC,
        IRecipeOutcome.class
    );
    public static final RecipeComponent<FluidStackPredicate> FLUID_STACK_PREDICATE = register(
        "fluid_stack_predicate",
        FluidStackPredicate.CODEC,
        FluidStackPredicate.class
    );
    public static final RecipeComponent<FluidStackTemplate> FLUID_STACK_TEMPLATE = register(
        "fluid_stack_template",
        FluidStackTemplate.CODEC,
        FluidStackTemplate.class
    );
    public static final RecipeComponent<List<FluidStackTemplate>> CAULDRON_TRANSFORMS = register(
        "cauldron_transforms",
        CAULDRON_TRANSFORMS_CODEC,
        List.class
    );
    public static final RecipeComponent<WeightedChanceBlockStates> WEIGHTED_CHANCE_BLOCK_STATES = register(
        "weighted_chance_block_states",
        WeightedChanceBlockStates.CODEC.codec(),
        WeightedChanceBlockStates.class
    );
    public static final RecipeComponent<HasAnvil> HAS_ANVIL = register(
        "has_anvil",
        HasAnvil.CODEC.codec(),
        HasAnvil.class
    );
    public static final RecipeComponent<ProduceHeat.HeatData> HEAT_DATA = register(
        "heat_data",
        ProduceHeat.HeatData.CODEC,
        ProduceHeat.HeatData.class
    );
    public static final RecipeComponent<Distance> DISTANCE = register(
        "distance",
        Distance.CODEC,
        Distance.class
    );
    public static final RecipeComponent<MultiblockDefinition> MULTIBLOCK_DEFINITION = register(
        "multiblock_definition",
        MultiblockUtil.DEFINITION_CODEC,
        MultiblockDefinition.class
    );
    public static final RecipeComponent<ModifySpawnerAction> MODIFY_SPAWNER_ACTION = register(
        "modify_spawner_action",
        ModifySpawnerAction.CODEC.codec(),
        ModifySpawnerAction.class
    );
    public static final RecipeComponent<EntityType<?>> ENTITY_TYPE = register(
        "entity_type",
        CodecUtil.ENTITY,
        EntityType.class
    );
    public static final RecipeComponent<TransformResult> TRANSFORM_RESULT = register(
        "transform_result",
        TransformResult.CODEC,
        TransformResult.class
    );
    public static final RecipeComponent<NumericTagValuePredicate> NUMERIC_TAG_VALUE_PREDICATE = register(
        "numeric_tag_value_predicate",
        NumericTagValuePredicate.CODEC,
        NumericTagValuePredicate.class
    );
    public static final RecipeComponent<TagModification> TAG_MODIFICATION = register(
        "tag_modification",
        TagModification.CODEC,
        TagModification.class
    );
    public static final RecipeComponent<TransformOptions> TRANSFORM_OPTIONS = register(
        "transform_options",
        TransformOptions.CODEC,
        TransformOptions.class
    );
    public static final RecipeComponent<HeightRange> HEIGHT_RANGE = register(
        "height_range",
        HeightRange.CODEC,
        HeightRange.class
    );
    public static final RecipeComponent<AroundRequirement> AROUND_REQUIREMENT = register(
        "around_requirement",
        AroundRequirement.CODEC,
        AroundRequirement.class
    );
    public static final RecipeComponent<MineralFountainHeat> MINERAL_FOUNTAIN_HEAT = register(
        "mineral_fountain_heat",
        MineralFountainHeat.CODEC,
        MineralFountainHeat.class
    );
    public static final RecipeComponent<BlockTransform> BLOCK_TRANSFORM = register(
        "block_transform",
        BlockTransform.CODEC,
        BlockTransform.class
    );
    public static final RecipeComponent<ProceduralProcessStep> PROCEDURAL_PROCESS_STEP = register(
        "procedural_process_step",
        ProceduralProcessStep.CODEC,
        ProceduralProcessStep.class
    );
    public static final RecipeComponent<LaserHitRecipe.LaserType> LASER_TYPE = register(
        "laser_type",
        LaserHitRecipe.LaserType.CODEC,
        LaserHitRecipe.LaserType.class
    );
    public static final RecipeComponent<Item> ITEM = register(
        "item",
        CodecUtil.ITEM,
        Item.class
    );
    public static final RecipeComponent<IResultModifier> RESULT_MODIFIER = register(
        "result_modifier",
        IResultModifier.CODEC,
        IResultModifier.class
    );
    public static final RecipeComponent<RecipeResult> RECIPE_RESULT = register(
        "recipe_result",
        RecipeResult.CODEC,
        RecipeResult.class
    );
    public static final RecipeComponent<List<RecipeResult>> RECIPE_RESULT_LIST = register(
        "recipe_result_list",
        RecipeResult.LIST_CODEC,
        List.class
    );
    public static final RecipeComponent<IFrostMaterialPredicate> FROST_MATERIAL_PREDICATE = register(
        "frost_material_predicate",
        IFrostMaterialPredicate.CODEC,
        IFrostMaterialPredicate.class
    );
    public static final RecipeComponent<FrostSmithingOption> FROST_SMITHING_OPTION = register(
        "frost_smithing_option",
        FrostSmithingOption.CODEC,
        FrostSmithingOption.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.Category> PLANET_RESOURCE_CATEGORY = register(
        "planet_resource_category",
        PlanetResourceRecipe.Category.CODEC,
        PlanetResourceRecipe.Category.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.MineralData> PLANET_MINERAL_DATA = register(
        "planet_mineral_data",
        PlanetResourceRecipe.MineralData.CODEC,
        PlanetResourceRecipe.MineralData.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.FluidData> PLANET_FLUID_DATA = register(
        "planet_fluid_data",
        PlanetResourceRecipe.FluidData.CODEC,
        PlanetResourceRecipe.FluidData.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.GiantData> PLANET_GIANT_DATA = register(
        "planet_giant_data",
        PlanetResourceRecipe.GiantData.CODEC,
        PlanetResourceRecipe.GiantData.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.BiologicalData> PLANET_BIOLOGICAL_DATA = register(
        "planet_biological_data",
        PlanetResourceRecipe.BiologicalData.CODEC,
        PlanetResourceRecipe.BiologicalData.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.OfferingData> PLANET_OFFERING_DATA = register(
        "planet_offering_data",
        PlanetResourceRecipe.OfferingData.CODEC,
        PlanetResourceRecipe.OfferingData.class
    );
    public static final RecipeComponent<PlanetResourceRecipe.WastelandData> PLANET_WASTELAND_DATA = register(
        "planet_wasteland_data",
        PlanetResourceRecipe.WastelandData.CODEC,
        PlanetResourceRecipe.WastelandData.class
    );
    public static final RecipeComponent<TempleDemandRecipe.Category> TEMPLE_DEMAND_CATEGORY = register(
        "temple_demand_category",
        TempleDemandRecipe.Category.CODEC,
        TempleDemandRecipe.Category.class
    );
    public static final RecipeComponent<TempleDemandRecipe.Entry> TEMPLE_DEMAND_ENTRY = register(
        "temple_demand_entry",
        TempleDemandRecipe.Entry.CODEC,
        TempleDemandRecipe.Entry.class
    );
    public static final RecipeComponent<ColorRGBA> COLOR_RGBA = register(
        "color_rgba",
        ATMOSPHERE_COLOR_CODEC,
        ColorRGBA.class
    );
    public static final RecipeComponent<LiquidCoverage> LIQUID_COVERAGE = register(
        "liquid_coverage",
        LIQUID_COVERAGE_CODEC,
        LiquidCoverage.class
    );
    public static final RecipeComponent<SpecialCelestialResources> SPECIAL_CELESTIAL_RESOURCES = register(
        "special_celestial_resources",
        SpecialCelestialResources.CODEC,
        SpecialCelestialResources.class
    );
    public static final RecipeComponent<CelestialTravelData> CELESTIAL_TRAVEL_DATA = register(
        "celestial_travel_data",
        CelestialTravelData.CODEC,
        CelestialTravelData.class
    );

    private static <T> RecipeComponent<T> register(String name, Codec<T> codec, Class<?> typeClass) {
        ResourceKey<RecipeComponentType<?>> key = RecipeComponentType.key(AnvilCraft.of(name));
        RecipeComponent<T> component = new SimpleComponent<>(key, codec, TypeInfo.of(typeClass), name);
        COMPONENTS.add(component);
        return component;
    }

    private record SimpleComponent<T>(
        ResourceKey<RecipeComponentType<?>> type,
        Codec<T> codec,
        TypeInfo typeInfo,
        String name
    ) implements RecipeComponent<T> {
        @Override
        public String toString() {
            return this.name;
        }
    }
}
