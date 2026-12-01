package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;

public interface SolidLiquidRecipeSchema extends CauldronSchemaSupport {
    @SuppressWarnings("unused")
    class SolidLiquidKubeRecipe extends ItemCauldronKubeRecipe<SolidLiquidKubeRecipe> {
        public SolidLiquidKubeRecipe maxEfficiency(int maxEfficiency) {
            this.setValue(MAX_EFFICIENCY, maxEfficiency);
            this.save();
            return this;
        }
    }

    RecipeKey<Integer> MAX_EFFICIENCY = NumberComponent.INT
        .otherKey("max_efficiency")
        .optional(Integer.MAX_VALUE);

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED, MAX_EFFICIENCY)
        .factory(new KubeRecipeFactory(AnvilCraft.of("solid_liquid"), SolidLiquidKubeRecipe.class, SolidLiquidKubeRecipe::new))
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM, CHANCE, IGNITED, MAX_EFFICIENCY)
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME, TRANSFORM)
        .constructor(INGREDIENTS, RESULTS, FLUID, CONSUME)
        .constructor(INGREDIENTS, RESULTS, FLUID)
        .constructor(INGREDIENTS, RESULTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
