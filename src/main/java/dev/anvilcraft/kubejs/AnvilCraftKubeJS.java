package dev.anvilcraft.kubejs;

import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.ChargerChargingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.EnergyWeaponMakeRecipeSchema;
import dev.anvilcraft.kubejs.recipe.FluidMixingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.JewelCraftingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.LaserHitRecipeSchema;
import dev.anvilcraft.kubejs.recipe.PortalConversionRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.AnvilCollisionCraftRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.BlockCompressRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.BlockCrushRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.BlockProcessingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.BlockSmearRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.FastCookingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.InWorldRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.ItemCompressRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.ItemInjectRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.ItemProcessRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.MassInjectRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.NeutronIrradiationRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.ProceduralProcessRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.SolidLiquidRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.SqueezingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.SuperHeatingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.anvil.TimeWarpRecipeSchema;
import dev.anvilcraft.kubejs.recipe.celestial.PlanetResourceRecipeSchema;
import dev.anvilcraft.kubejs.recipe.celestial.SpecialCelestialBodyRecipeSchema;
import dev.anvilcraft.kubejs.recipe.celestial.SpecialCelestialResources;
import dev.anvilcraft.kubejs.recipe.celestial.TempleDemandRecipeSchema;
import dev.anvilcraft.kubejs.recipe.components.BlockStatePredicateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceBlockStateComponent;
import dev.anvilcraft.kubejs.recipe.components.ChanceItemStackComponent;
import dev.anvilcraft.kubejs.recipe.components.IngredientListComponent;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.recipe.frost.DeformationRecipeSchema;
import dev.anvilcraft.kubejs.recipe.frost.PermutationRecipeSchema;
import dev.anvilcraft.kubejs.recipe.mineral.MineralFountainActiveRecipeSchema;
import dev.anvilcraft.kubejs.recipe.mineral.MineralFountainPassiveRecipeSchema;
import dev.anvilcraft.kubejs.recipe.mineral.MineralFountainReplacementRecipeSchema;
import dev.anvilcraft.kubejs.recipe.multiblock.Multiblock4DRecipeSchema;
import dev.anvilcraft.kubejs.recipe.multiblock.MultiblockConversionRecipeSchema;
import dev.anvilcraft.kubejs.recipe.multiblock.MultiblockRecipeSchema;
import dev.anvilcraft.kubejs.recipe.multiple.MultipleToOneSmithingRecipeSchema;
import dev.anvilcraft.kubejs.recipe.transform.MobTransformRecipeSchema;
import dev.anvilcraft.kubejs.recipe.transform.MobTransformWithItemRecipeSchema;
import dev.anvilcraft.kubejs.wrapper.BlockWrapper;
import dev.anvilcraft.lib.v2.multiblock.dynamic.definition.MultiblockDefinition;
import dev.anvilcraft.lib.v2.recipe.AnvilLibRecipe;
import dev.anvilcraft.lib.v2.recipe.outcome.IRecipeOutcome;
import dev.anvilcraft.lib.v2.recipe.predicate.IRecipePredicate;
import dev.anvilcraft.lib.v2.recipe.trigger.IRecipeTrigger;
import dev.anvilcraft.lib.v2.util.predicate.BlockStatePredicate;
import dev.anvilcraft.lib.v2.util.predicate.ChanceBlockState;
import dev.anvilcraft.lib.v2.util.predicate.ChanceItemStack;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.anvilcraft.lib.v2.util.predicate.WeightedChanceBlockStates;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.heat.HeatTier;
import dev.dubhe.anvilcraft.api.portal.PortalType;
import dev.dubhe.anvilcraft.api.recipe.result.RecipeResult;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialTravelData;
import dev.dubhe.anvilcraft.block.entity.celestial.LiquidCoverage;
import dev.dubhe.anvilcraft.recipe.LaserHitRecipe;
import dev.dubhe.anvilcraft.recipe.anvil.collision.BlockTransform;
import dev.dubhe.anvilcraft.recipe.anvil.outcome.ProduceHeat;
import dev.dubhe.anvilcraft.recipe.anvil.predicate.block.HasAnvil;
import dev.dubhe.anvilcraft.recipe.anvil.predicate.block.HasCauldron;
import dev.dubhe.anvilcraft.recipe.anvil.procedural.ProceduralProcessStep;
import dev.dubhe.anvilcraft.recipe.anvil.util.Distance;
import dev.dubhe.anvilcraft.recipe.celestial.PlanetResourceRecipe;
import dev.dubhe.anvilcraft.recipe.celestial.SpecialCelestialBodyRecipe;
import dev.dubhe.anvilcraft.recipe.celestial.TempleDemandRecipe;
import dev.dubhe.anvilcraft.recipe.frost.FrostSmithingOption;
import dev.dubhe.anvilcraft.recipe.mineral.AroundRequirement;
import dev.dubhe.anvilcraft.recipe.mineral.HeightRange;
import dev.dubhe.anvilcraft.recipe.mineral.MineralFountainHeat;
import dev.dubhe.anvilcraft.recipe.multiblock.ModifySpawnerAction;
import dev.dubhe.anvilcraft.recipe.transform.NumericTagValuePredicate;
import dev.dubhe.anvilcraft.recipe.transform.TagModification;
import dev.dubhe.anvilcraft.recipe.transform.TransformOptions;
import dev.dubhe.anvilcraft.util.FluidStackPredicate;
import dev.latvian.mods.kubejs.plugin.ClassFilter;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentTypeRegistry;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchemaRegistry;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import dev.latvian.mods.kubejs.script.TypeWrapperRegistry;
import net.minecraft.world.level.block.Block;

public class AnvilCraftKubeJS implements KubeJSPlugin {
    @Override
    public void registerClasses(ClassFilter filter) {
        filter.allow("dev.dubhe.anvilcraft");
        filter.allow("dev.anvilcraft.lib");
        filter.allow("dev.anvilcraft.kubejs");
    }

    @Override
    public void registerBindings(BindingRegistry bindings) {
        bindings.add("ChanceItemStack", ChanceItemStack.class);
        bindings.add("ChanceBlockState", ChanceBlockState.class);
        bindings.add("WeightedChanceBlockStates", WeightedChanceBlockStates.class);
        bindings.add("BlockStatePredicate", BlockStatePredicate.class);
        bindings.add("ItemIngredientPredicate", ItemIngredientPredicate.class);
        bindings.add("FluidStackPredicate", FluidStackPredicate.class);
        bindings.add("MultiblockDefinition", MultiblockDefinition.class);
        bindings.add("HasCauldron", HasCauldron.class);
        bindings.add("HasAnvil", HasAnvil.class);
        bindings.add("ProduceHeat", ProduceHeat.class);
        bindings.add("Distance", Distance.class);
        bindings.add("HeatTier", HeatTier.class);
        bindings.add("HeightRange", HeightRange.class);
        bindings.add("AroundRequirement", AroundRequirement.class);
        bindings.add("MineralFountainHeat", MineralFountainHeat.class);
        bindings.add("ModifySpawnerAction", ModifySpawnerAction.class);
        bindings.add("BlockTransform", BlockTransform.class);
        bindings.add("ProceduralProcessStep", ProceduralProcessStep.class);
        bindings.add("PortalType", PortalType.class);
        bindings.add("LaserType", LaserHitRecipe.LaserType.class);
        bindings.add("RecipeResult", RecipeResult.class);
        bindings.add("FrostSmithingOption", FrostSmithingOption.class);

        bindings.add("ValueFunction", NumericTagValuePredicate.ValueFunction.class);
        bindings.add("ModifyOperation", TagModification.ModifyOperation.class);
        bindings.add("TransformOptions", TransformOptions.class);

        bindings.add("PlanetResourceCategory", PlanetResourceRecipe.Category.class);
        bindings.add("TempleDemandCategory", TempleDemandRecipe.Category.class);
        bindings.add("LiquidCoverage", LiquidCoverage.class);
        bindings.add("CelestialTravelData", CelestialTravelData.class);
        bindings.add("SpecialCelestialResources", SpecialCelestialResources.class);
        bindings.add("CelestialWeightedEntry", SpecialCelestialBodyRecipe.WeightedEntry.class);
        bindings.add("CelestialDemandEntry", SpecialCelestialBodyRecipe.DemandEntry.class);

        // 绑定配方接口类型
        bindings.add("IRecipeTrigger", IRecipeTrigger.class);
        bindings.add("IRecipePredicate", IRecipePredicate.class);
        bindings.add("IRecipeOutcome", IRecipeOutcome.class);
    }

    @Override
    public void registerRecipeComponents(RecipeComponentTypeRegistry registry) {
        registry.unit(BlockStatePredicateComponent.INSTANCE);
        registry.unit(ChanceBlockStateComponent.INSTANCE);
        registry.unit(ChanceItemStackComponent.INSTANCE);
        registry.unit(ItemIngredientPredicateComponent.INSTANCE);
        registry.unit(IngredientListComponent.INSTANCE);
        for (RecipeComponent<?> component : AnvilCraftRecipeComponents.ALL_COMPONENTS) {
            registry.unit(component);
        }
    }

    @Override
    public void registerRecipeSchemas(RecipeSchemaRegistry registry) {
        registry.register(AnvilCraft.of("block_compress"), BlockCompressRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("block_crush"), BlockCrushRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("block_smear"), BlockSmearRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("block_processing"), BlockProcessingRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("item_crush"), ItemProcessRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("item_compress"), ItemCompressRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("unpack"), ItemProcessRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("stamping"), ItemProcessRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("stamping_diff"), ItemProcessRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("mesh"), ItemProcessRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("super_heating"), SuperHeatingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("fast_cooking"), FastCookingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("solid_liquid"), SolidLiquidRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("neutron_irradiation"), NeutronIrradiationRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("item_inject"), ItemInjectRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("mass_inject"), MassInjectRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("squeezing"), SqueezingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("time_warp"), TimeWarpRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("anvil_collision"), AnvilCollisionCraftRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("procedural_process"), ProceduralProcessRecipeSchema.SCHEMA);

        // 注册 InWorldRecipe
        registry.register(AnvilLibRecipe.of("in_world_recipe"), InWorldRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("fluid_mixing"), FluidMixingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("charger_charging"), ChargerChargingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("energy_weapon_make"), EnergyWeaponMakeRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("laser_hit"), LaserHitRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("portal_conversion"), PortalConversionRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("multiblock"), MultiblockRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("multiblock_conversion"), MultiblockConversionRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("4d_multiblock"), Multiblock4DRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("mob_transform"), MobTransformRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("mob_transform_with_item"), MobTransformWithItemRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("mineral_fountain_active"), MineralFountainActiveRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("mineral_fountain_passive"), MineralFountainPassiveRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("mineral_fountain_replacement"), MineralFountainReplacementRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("jewel_crafting"), JewelCraftingRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("two_to_one_smithing"), MultipleToOneSmithingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("four_to_one_smithing"), MultipleToOneSmithingRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("eight_to_one_smithing"), MultipleToOneSmithingRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("permutation"), PermutationRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("deformation"), DeformationRecipeSchema.SCHEMA);

        registry.register(AnvilCraft.of("planet_resource"), PlanetResourceRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("temple_demand"), TempleDemandRecipeSchema.SCHEMA);
        registry.register(AnvilCraft.of("special_celestial_body"), SpecialCelestialBodyRecipeSchema.SCHEMA);
    }

    @Override
    public void registerTypeWrappers(TypeWrapperRegistry registry) {
        registry.register(Block.class, BlockWrapper::fromString);
    }
}
