package dev.anvilcraft.kubejs.recipe.anvil;

import dev.anvilcraft.kubejs.recipe.AnvilCraftKubeRecipe;
import dev.anvilcraft.kubejs.recipe.IDRecipeConstructor;
import dev.anvilcraft.kubejs.recipe.components.ChanceItemStackComponent;
import dev.anvilcraft.kubejs.recipe.components.IngredientListComponent;
import dev.anvilcraft.lib.v2.util.predicate.ChanceItemStack;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.storage.loot.providers.number.BinomialDistributionGenerator;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;

import java.util.ArrayList;
import java.util.List;

public interface StampingUniqueItemsRecipeSchema {
    @SuppressWarnings("unused")
    class StampingUniqueItemsKubeRecipe extends AnvilCraftKubeRecipe {
        public StampingUniqueItemsKubeRecipe requires(Ingredient ingredient, int count) {
            List<Ingredient> list = this.computeIfAbsent(INGREDIENTS, ArrayList::new);
            for (int i = 0; i < count; i++) {
                list.add(ingredient);
            }
            this.save();
            return this;
        }

        public StampingUniqueItemsKubeRecipe requires(Ingredient ingredient) {
            return this.requires(ingredient, 1);
        }

        public StampingUniqueItemsKubeRecipe result(ItemStack result, NumberProvider count) {
            this.computeIfAbsent(RESULTS, ArrayList::new)
                .add(ChanceItemStack.of(result, count));
            this.save();
            return this;
        }

        public StampingUniqueItemsKubeRecipe result(ItemStack result, float chance) {
            return this.result(result, BinomialDistributionGenerator.binomial(result.getCount(), chance));
        }

        public StampingUniqueItemsKubeRecipe result(ItemStack result) {
            return this.result(result, ConstantValue.exactly(result.getCount()));
        }

        @Override
        protected void validate() {
        }
    }

    RecipeKey<List<Ingredient>> INGREDIENTS = IngredientListComponent.TYPE
        .inputKey("ingredients")
        .defaultOptional();
    RecipeKey<List<ChanceItemStack>> RESULTS = ChanceItemStackComponent.INSTANCE
        .asList()
        .outputKey("results")
        .defaultOptional();

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENTS, RESULTS)
        .factory(new KubeRecipeFactory(
            AnvilCraft.of("stamping_unique_items"),
            StampingUniqueItemsKubeRecipe.class,
            StampingUniqueItemsKubeRecipe::new
        ))
        .constructor(INGREDIENTS, RESULTS)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
