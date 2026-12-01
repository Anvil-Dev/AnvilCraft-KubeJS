package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.IngredientComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.crafting.Ingredient;

public interface MassInjectRecipeSchema {
    @SuppressWarnings("unused")
    class MassInjectKubeRecipe extends AnvilCraftKubeRecipe {
        public MassInjectKubeRecipe ingredient(Ingredient ingredient) {
            this.setValue(INGREDIENT, ingredient);
            this.save();
            return this;
        }

        public MassInjectKubeRecipe mass(int mass) {
            this.setValue(MASS, mass);
            this.save();
            return this;
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<Ingredient> INGREDIENT = IngredientComponent.INGREDIENT
        .inputKey("ingredient")
        .defaultOptional();
    RecipeKey<Integer> MASS = NumberComponent.INT
        .otherKey("mass")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENT, MASS)
        .factory(new KubeRecipeFactory(AnvilCraft.of("mass_inject"), MassInjectKubeRecipe.class, MassInjectKubeRecipe::new))
        .constructor(INGREDIENT, MASS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
