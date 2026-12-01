package dev.anvilcraft.kubejs.recipe;

import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.IngredientComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public interface ChargerChargingRecipeSchema {
    @SuppressWarnings("unused")
    class ChargerChargingKubeRecipe extends AnvilCraftKubeRecipe {
        public ChargerChargingKubeRecipe requires(Ingredient ingredient) {
            this.setValue(INGREDIENT, ingredient);
            this.save();
            return this;
        }

        public ChargerChargingKubeRecipe result(ItemStack result) {
            this.setValue(RESULT, result);
            this.save();
            return this;
        }

        public ChargerChargingKubeRecipe power(int power) {
            this.setValue(POWER, power);
            this.save();
            return this;
        }

        public ChargerChargingKubeRecipe time(int time) {
            this.setValue(TIME, time);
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
    RecipeKey<ItemStack> RESULT = ItemStackComponent.ITEM_STACK
        .outputKey("result")
        .defaultOptional();
    RecipeKey<Integer> POWER = NumberComponent.INT
        .otherKey("power")
        .defaultOptional();
    RecipeKey<Integer> TIME = NumberComponent.INT
        .otherKey("time")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENT, RESULT, POWER, TIME)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("charger_charging"),
            ChargerChargingKubeRecipe.class,
            ChargerChargingKubeRecipe::new
        ))
        .constructor(INGREDIENT, RESULT, POWER, TIME)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
