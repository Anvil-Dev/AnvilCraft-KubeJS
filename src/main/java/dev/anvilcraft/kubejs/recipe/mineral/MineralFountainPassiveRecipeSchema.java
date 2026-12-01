package dev.anvilcraft.kubejs.recipe.mineral;

import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;

public interface MineralFountainPassiveRecipeSchema extends MineralFountainSchemaSupport {
    @SuppressWarnings("unused")
    class MineralFountainPassiveKubeRecipe extends MineralFountainKubeRecipe<MineralFountainPassiveKubeRecipe> {
        public MineralFountainPassiveKubeRecipe weight(int weight) {
            this.setValue(WEIGHT, weight);
            this.save();
            return this;
        }
    }

    RecipeSchema SCHEMA = new RecipeSchema(
        DIMENSION,
        HEIGHT,
        PRIORITY,
        WEIGHT,
        FROM_BLOCK,
        TO_BLOCK,
        HEAT,
        TO_FLUID
    )
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("mineral_fountain_passive"),
            MineralFountainPassiveKubeRecipe.class,
            MineralFountainPassiveKubeRecipe::new
        ))
        .constructor(FROM_BLOCK, TO_BLOCK)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
