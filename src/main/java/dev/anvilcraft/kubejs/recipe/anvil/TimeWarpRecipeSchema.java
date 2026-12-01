package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftRecipeComponents;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.ItemIngredientPredicateComponent;
import dev.anvilcraft.kubejs.wrapper.TagKeyWrapper;
import dev.anvilcraft.lib.v2.util.predicate.ItemIngredientPredicate;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.dubhe.anvilcraft.api.heat.HeatTier;
import dev.dubhe.anvilcraft.recipe.anvil.outcome.ProduceHeat;
import dev.dubhe.anvilcraft.recipe.anvil.util.Distance;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public interface TimeWarpRecipeSchema extends CauldronSchemaSupport {
    @SuppressWarnings({"unused"})
    class TimeWarpKubeRecipe extends ItemCauldronKubeRecipe<TimeWarpKubeRecipe> {
        public TimeWarpKubeRecipe heat(HeatTier tier, int duration) {
            this.computeIfAbsent(HEAT, ArrayList::new).add(new ProduceHeat.HeatData(tier, duration));
            this.save();
            return this;
        }

        public TimeWarpKubeRecipe distance(Distance distance) {
            this.setValue(DISTANCE, distance);
            this.save();
            return this;
        }

        public TimeWarpKubeRecipe catalyst(ItemStack catalyst) {
            this.computeIfAbsent(CATALYSTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item().of(toItemStackTemplate(catalyst)).build());
            this.save();
            return this;
        }

        public TimeWarpKubeRecipe catalystTag(String catalystTag, int count) {
            this.computeIfAbsent(CATALYSTS, ArrayList::new)
                .add(ItemIngredientPredicate.Builder.item()
                    .of(BuiltInRegistries.ITEM, TagKeyWrapper.fromString(catalystTag, Registries.ITEM))
                    .withCount(count)
                    .build());
            this.save();
            return this;
        }

        public TimeWarpKubeRecipe catalystTag(String catalystTag) {
            return this.catalystTag(catalystTag, 1);
        }
    }

    RecipeKey<List<ProduceHeat.HeatData>> HEAT = AnvilCraftRecipeComponents.HEAT_DATA
        .asList()
        .otherKey("heat")
        .optional(List.of());
    RecipeKey<Distance> DISTANCE = AnvilCraftRecipeComponents.DISTANCE
        .otherKey("distance")
        .optional(Distance.DEFAULT);
    RecipeKey<List<ItemIngredientPredicate>> CATALYSTS = ItemIngredientPredicateComponent.INSTANCE
        .asList()
        .inputKey("catalysts")
        .optional(List.of());

    RecipeSchema SCHEMA = new RecipeSchema(
        INGREDIENTS,
        RESULTS,
        FLUID,
        CONSUME,
        TRANSFORM,
        CHANCE,
        IGNITED,
        HEAT,
        DISTANCE,
        CATALYSTS
    )
        .factory(new KubeRecipeFactory(AnvilCraft.of("time_warp"), TimeWarpKubeRecipe.class, TimeWarpKubeRecipe::new))
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED, HEAT, DISTANCE, CATALYSTS)
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM)
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME)
        .constructor(INGREDIENTS, RESULTS, FLUID)
        .constructor(INGREDIENTS, RESULTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
