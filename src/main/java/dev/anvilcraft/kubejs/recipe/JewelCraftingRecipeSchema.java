package dev.anvilcraft.kubejs.recipe;

import dev.anvilcraft.kubejs.recipe.components.IngredientListComponent;
import dev.dubhe.anvilcraft.AnvilCraft;
import dev.latvian.mods.kubejs.recipe.KubeRecipe;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.BooleanComponent;
import dev.latvian.mods.kubejs.recipe.component.ItemStackComponent;
import dev.latvian.mods.kubejs.recipe.schema.KubeRecipeFactory;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.List;

public interface JewelCraftingRecipeSchema {
    @SuppressWarnings({"DataFlowIssue", "unused"})
    class JewelCraftingKubeRecipe extends KubeRecipe {
        public JewelCraftingKubeRecipe requires(Ingredient ingredient, int count) {
            if (getValue(INGREDIENTS) == null) setValue(INGREDIENTS, new ArrayList<>());
            for (int i = 0; i < count; i++) {
                getValue(INGREDIENTS).add(ingredient);
            }
            save();
            return this;
        }

        public JewelCraftingKubeRecipe requires(Ingredient ingredient) {
            return requires(ingredient, 1);
        }

        public JewelCraftingKubeRecipe result(ItemStack result) {
            setValue(RESULT, result);
            save();
            return this;
        }

        public JewelCraftingKubeRecipe hasVanishingCurse(boolean hasVanishingCurse) {
            setValue(HAS_VANISHING_CURSE, hasVanishingCurse);
            save();
            return this;
        }
    }

    RecipeKey<List<Ingredient>> INGREDIENTS = IngredientListComponent.INSTANCE.inputKey("ingredients").defaultOptional();
    RecipeKey<ItemStack> RESULT = ItemStackComponent.ITEM_STACK.outputKey("result").defaultOptional();
    RecipeKey<Boolean> HAS_VANISHING_CURSE = BooleanComponent.BOOLEAN.otherKey("has_vanishing_curse").optional(true);

    RecipeSchema SCHEMA = new RecipeSchema(INGREDIENTS, RESULT, HAS_VANISHING_CURSE)
        .factory(new KubeRecipeFactory(AnvilCraft.of("jewel_crafting"), JewelCraftingKubeRecipe.class, JewelCraftingKubeRecipe::new))
        .constructor(INGREDIENTS, RESULT, HAS_VANISHING_CURSE)
        .constructor(INGREDIENTS, RESULT)
        .constructor(new IDRecipeConstructor())
        .constructor();
}
